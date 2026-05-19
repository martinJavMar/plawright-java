package blass.academy.listeners;

import blass.academy.utils.FileManager;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.util.concurrent.atomic.AtomicBoolean;

public class GlobalEvidenceCleaner implements BeforeAllCallback {
    private static final AtomicBoolean cleaned = new AtomicBoolean(false);

    @Override
    public void beforeAll(@NonNull ExtensionContext context) {
        if (cleaned.compareAndSet(false, true)) {
            FileManager.eliminarEvidencias();
        }
    }
}