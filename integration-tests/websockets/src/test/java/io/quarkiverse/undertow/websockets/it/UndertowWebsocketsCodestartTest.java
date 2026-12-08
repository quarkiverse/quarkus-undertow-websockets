package io.quarkiverse.undertow.websockets.it;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.devtools.codestarts.quarkus.QuarkusCodestartCatalog.Language;
import io.quarkus.devtools.testing.codestarts.QuarkusCodestartTest;

public class UndertowWebsocketsCodestartTest {

    @RegisterExtension
    public static QuarkusCodestartTest codestartTest = QuarkusCodestartTest.builder()
            .languages(Language.JAVA, Language.KOTLIN)
            .setupStandaloneExtensionTest("io.quarkiverse.undertow-websockets:quarkus-undertow-websockets")
            .build();

    /**
     * Make sure the generated code meets the expectations.
     * <br>
     * The generated code uses mocked data to be immutable and allow snapshot testing.
     */
    @Test
    void testContent() throws Throwable {
        codestartTest.checkGeneratedSource("org.acme.StartWebSocket");
    }

    /**
     * This test runs the build (with tests) on generated projects for all selected languages
     */
    @Test
    void buildAllProjects() throws Throwable {
        codestartTest.buildAllProjects();
    }
}
