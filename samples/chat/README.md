# Undertow WebSockets sample: chat

A simple chat application using the Jakarta WebSocket API with the Quarkus Undertow WebSockets extension.

It is the application built in the [Undertow WebSockets guide](https://docs.quarkiverse.io/quarkus-undertow-websockets/dev/).

## Running the application

From the root of the repository, build the extension first:

```shell
mvn install -DskipTests
```

Then start the sample in dev mode:

```shell
cd samples/chat
mvn quarkus:dev
```

Open http://localhost:8080 in two browser windows, pick a name in each of them and start chatting.
