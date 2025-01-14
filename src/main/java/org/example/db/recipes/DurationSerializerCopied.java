package org.example.db.recipes;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.time.LocalDate;

public interface DurationSerializerCopied {
    void serialize(LocalDate value, JsonGenerator gen, SerializerProvider serializers) throws IOException, IOException;
}
