# Quarkus Undertow WebSockets

[![Version](https://img.shields.io/maven-central/v/io.quarkiverse.undertow-websockets/quarkus-undertow-websockets?logo=apache-maven&style=flat-square)](https://central.sonatype.com/artifact/io.quarkiverse.undertow-websockets/quarkus-undertow-websockets-parent)

[Jakarta WebSocket](https://jakarta.ee/specifications/websocket/) support for Quarkus, based on Undertow.

This project provides two extensions:

- `io.quarkiverse.undertow-websockets:quarkus-undertow-websockets`: WebSocket server and client support
- `io.quarkiverse.undertow-websockets:quarkus-undertow-websockets-client`: WebSocket client support only

These extensions used to be part of Quarkus itself, as `io.quarkus:quarkus-websockets` and `io.quarkus:quarkus-websockets-client`.
See the [migration notes](https://docs.quarkiverse.io/quarkus-undertow-websockets/dev/migration.html) if you are coming from them.

If you don't need Jakarta WebSocket or Undertow, have a look at [WebSockets Next](https://quarkus.io/guides/websockets-next-tutorial), the modern WebSocket API of Quarkus.

## Documentation

The documentation is available at <https://docs.quarkiverse.io/quarkus-undertow-websockets/dev/>.

It is maintained in the `docs/` directory of this repository.

A sample chat application is available in [`samples/chat`](samples/chat).

## Contributors ✨

Thanks goes to these wonderful people ([emoji key](https://allcontributors.org/docs/en/emoji-key)):

<!-- ALL-CONTRIBUTORS-LIST:START - Do not remove or modify this section -->
<!-- prettier-ignore-start -->
<!-- markdownlint-disable -->
<!-- markdownlint-restore -->
<!-- prettier-ignore-end -->

<!-- ALL-CONTRIBUTORS-LIST:END -->

This project follows the [all-contributors](https://github.com/all-contributors/all-contributors) specification. Contributions of any kind welcome!
