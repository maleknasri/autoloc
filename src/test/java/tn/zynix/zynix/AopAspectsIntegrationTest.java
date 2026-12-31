package tn.zynix.zynix;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.zynix.zynix.Service.IClientService;
import tn.zynix.zynix.Service.IContratService;
import tn.zynix.zynix.config.ExceptionHandlingAspect;
import tn.zynix.zynix.config.LoggingAspect;
import tn.zynix.zynix.config.PerformanceAspect;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class AopAspectsIntegrationTest {

    @Autowired
    private IContratService contratService;

    @Autowired
    private IClientService clientService;

    private ListAppender<ILoggingEvent> logAppender;
    private Logger loggingAspectLogger;
    private Logger performanceAspectLogger;
    private Logger exceptionAspectLogger;

    @BeforeEach
    void setUp() {
        logAppender = new ListAppender<>();
        logAppender.start();

        loggingAspectLogger = (Logger) LoggerFactory.getLogger(LoggingAspect.class);
        performanceAspectLogger = (Logger) LoggerFactory.getLogger(PerformanceAspect.class);
        exceptionAspectLogger = (Logger) LoggerFactory.getLogger(ExceptionHandlingAspect.class);

        loggingAspectLogger.addAppender(logAppender);
        performanceAspectLogger.addAppender(logAppender);
        exceptionAspectLogger.addAppender(logAppender);
    }

    @AfterEach
    void tearDown() {
        loggingAspectLogger.detachAppender(logAppender);
        performanceAspectLogger.detachAppender(logAppender);
        exceptionAspectLogger.detachAppender(logAppender);
        logAppender.stop();
    }

    @Test
    void testAopLoggingAndPerformanceOnNormalExecution() {
        contratService.findContratsByClientNomAndPrenom("Ben Ali", "Sami");
        clientService.findTop5Clients();

        List<String> messages = logAppender.list.stream()
                .map(ILoggingEvent::getFormattedMessage)
                .toList();

        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @Before]") && m.contains("findContratsByClientNomAndPrenom")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @AfterReturning]") && m.contains("findContratsByClientNomAndPrenom")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @After]") && m.contains("findContratsByClientNomAndPrenom")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @Around]") && m.contains("findContratsByClientNomAndPrenom")));
    }

    @Test
    void testAopAfterThrowingAndAfterOnException() {
        assertThrows(RuntimeException.class, () -> contratService.findContratById(999999L));

        List<String> messages = logAppender.list.stream()
                .map(ILoggingEvent::getFormattedMessage)
                .toList();

        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @Before]") && m.contains("findContratById")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @AfterThrowing]") && m.contains("findContratById") && m.contains("Contrat introuvable")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @After]") && m.contains("findContratById")));
        assertTrue(messages.stream().anyMatch(m -> m.contains("[AOP @Around]") && m.contains("findContratById")));
    }
}
