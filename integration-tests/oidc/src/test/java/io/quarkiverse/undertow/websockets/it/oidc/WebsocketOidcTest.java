package io.quarkiverse.undertow.websockets.it.oidc;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

import jakarta.websocket.ContainerProvider;
import jakarta.websocket.Endpoint;
import jakarta.websocket.EndpointConfig;
import jakarta.websocket.MessageHandler;
import jakarta.websocket.Session;

import org.junit.jupiter.api.Test;

import io.quarkiverse.undertow.websockets.BearerTokenClientEndpointConfigurator;
import io.quarkus.test.common.http.TestHTTPResource;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.keycloak.client.KeycloakTestClient;

@QuarkusTest
public class WebsocketOidcTest {

    @TestHTTPResource("secured-hello")
    URI wsUri;

    KeycloakTestClient client = new KeycloakTestClient();

    @Test
    public void websocketTest() throws Exception {
        LinkedBlockingDeque<String> message = new LinkedBlockingDeque<>();
        Session session = ContainerProvider.getWebSocketContainer().connectToServer(new Endpoint() {
            @Override
            public void onOpen(Session session, EndpointConfig endpointConfig) {
                session.addMessageHandler(new MessageHandler.Whole<String>() {
                    @Override
                    public void onMessage(String s) {
                        message.add(s);
                    }
                });
                session.getAsyncRemote().sendText("hello");
            }
        }, new BearerTokenClientEndpointConfigurator(client.getAccessToken("alice")), wsUri);

        try {
            assertThat(message.poll(20, TimeUnit.SECONDS)).isEqualTo("hello alice");
        } finally {
            session.close();
        }
    }
}
