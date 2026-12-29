package com.example.booksapi.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.ThrowableProxyUtil;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.IOException;
import net.logstash.logback.composite.AbstractJsonProvider;

public class EmailMaskingMessageJsonProvider extends AbstractJsonProvider<ILoggingEvent> {

    @Override
    public void writeTo(JsonGenerator generator, ILoggingEvent event) throws IOException {
        generator.writeStringField("message", EmailMasker.mask(event.getFormattedMessage()));
        if (event.getThrowableProxy() != null) {
            String stackTrace = ThrowableProxyUtil.asString(event.getThrowableProxy());
            generator.writeStringField("stack_trace", EmailMasker.mask(stackTrace));
        }
    }
}
