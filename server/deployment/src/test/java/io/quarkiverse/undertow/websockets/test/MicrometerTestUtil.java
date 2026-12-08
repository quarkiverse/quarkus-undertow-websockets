package io.quarkiverse.undertow.websockets.test;

import java.util.Collection;
import java.util.stream.Collectors;

import io.micrometer.core.instrument.MeterRegistry;

final class MicrometerTestUtil {

    private MicrometerTestUtil() {
    }

    static String foundServerRequests(MeterRegistry registry, String message) {
        return message + "\nFound:\n" + listMeters(registry, "http.server.requests");
    }

    static String listMeters(MeterRegistry registry, String meterName) {
        return registry.find(meterName).meters().stream()
                .map(x -> x.getId().toString())
                .collect(Collectors.joining("\n"));
    }

    static <T> void waitForMeters(Collection<T> collection, int count) throws InterruptedException {
        int i = 0;
        do {
            Thread.sleep(3);
        } while (collection.size() < count && i++ < 10);
    }
}
