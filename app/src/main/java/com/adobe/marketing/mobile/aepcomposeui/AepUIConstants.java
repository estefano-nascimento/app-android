package com.adobe.marketing.mobile.aepcomposeui;

import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants;", "", "<init>", "()V", "", "DISMISS_BUTTON_SIZE", "I", "", "LOG_TAG", "Ljava/lang/String;", "DefaultStyle", "InteractionID"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AepUIConstants {
    public static final int $stable = 0;
    public static final int DISMISS_BUTTON_SIZE = 13;
    public static final AepUIConstants INSTANCE = new AepUIConstants();
    public static final String LOG_TAG = "AepComposeUI";

    private AepUIConstants() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants$InteractionID;", "", "<init>", "()V", "", "CARD_CLICKED", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class InteractionID {
        public static final int $stable = 0;
        public static final String CARD_CLICKED = "Card clicked";
        public static final InteractionID INSTANCE = new InteractionID();

        private InteractionID() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/AepUIConstants$DefaultStyle;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/FontWeight;", "BODY_FONT_WEIGHT", "Landroidx/compose/ui/text/font/FontWeight;", "getBODY_FONT_WEIGHT", "()Landroidx/compose/ui/text/font/FontWeight;", "", "BODY_TEXT_SIZE", "I", "BUTTON_FONT_WEIGHT", "getBUTTON_FONT_WEIGHT", "BUTTON_TEXT_SIZE", "IMAGE_PROGRESS_SPINNER_SIZE", "IMAGE_WIDTH", "SPACING", "TITLE_FONT_WEIGHT", "getTITLE_FONT_WEIGHT", "TITLE_TEXT_SIZE"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultStyle {
        private static final FontWeight BODY_FONT_WEIGHT;
        public static final int BODY_TEXT_SIZE = 13;
        private static final FontWeight BUTTON_FONT_WEIGHT;
        public static final int BUTTON_TEXT_SIZE = 13;
        public static final int IMAGE_PROGRESS_SPINNER_SIZE = 48;
        public static final int IMAGE_WIDTH = 100;
        public static final DefaultStyle INSTANCE = new DefaultStyle();
        public static final int SPACING = 8;
        private static final FontWeight TITLE_FONT_WEIGHT;
        public static final int TITLE_TEXT_SIZE = 15;

        private DefaultStyle() {
        }

        static {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            TITLE_FONT_WEIGHT = FontWeight.Companion.ColorUtils();
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            BODY_FONT_WEIGHT = FontWeight.Companion.IsEnabledMessageCompanion();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            BUTTON_FONT_WEIGHT = FontWeight.Companion.IsEnabledMessageCompanion();
        }

        public final FontWeight getTITLE_FONT_WEIGHT() {
            return TITLE_FONT_WEIGHT;
        }

        public final FontWeight getBUTTON_FONT_WEIGHT() {
            return BUTTON_FONT_WEIGHT;
        }

        public final FontWeight getBODY_FONT_WEIGHT() {
            return BODY_FONT_WEIGHT;
        }
    }
}
