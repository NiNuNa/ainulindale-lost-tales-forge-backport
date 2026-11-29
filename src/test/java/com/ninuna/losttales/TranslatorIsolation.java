package com.ninuna.losttales;

import com.ninuna.losttales.util.LostTalesCloseables;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.StringTranslate;
import org.junit.rules.ExternalResource;

/**
 * Keeps the game's translator to vanilla's words around a test class that
 * loads words into it.
 *
 * <p>{@link StringTranslate} holds one table for the whole test run, and
 * {@code StringTranslate.inject} adds to it for good. Many tests read the
 * translator without the mod's words and expect each key back as it is,
 * so a class that injects words takes this rule as a {@code @ClassRule}:
 * it puts vanilla's words back before the class and after it. The tests
 * then pass in whatever order the runner picks, which differs between
 * Windows and the Linux machines of the GitHub build.</p>
 */
public final class TranslatorIsolation extends ExternalResource {

    private static final String VANILLA_WORDS =
            "/assets/minecraft/lang/en_US.lang";

    @Override
    protected void before() {
        reset();
    }

    @Override
    protected void after() {
        reset();
    }

    /** Puts vanilla's words back as the translator's only words. */
    public static void reset() {
        Map<String, String> words = new HashMap<String, String>();
        InputStream in = StringTranslate.class.getResourceAsStream(VANILLA_WORDS);
        if (in != null) {
            try {
                words = StringTranslate.parseLangFile(in);
            } finally {
                LostTalesCloseables.closeQuietly(in);
            }
        }
        StringTranslate.replaceWith(words);
    }
}
