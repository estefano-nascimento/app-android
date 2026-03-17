package com.adobe.marketing.mobile.services.ui.message;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u00020\u0001:\u0004<=>?B©\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b&\u0010\"R\u001a\u0010\u0013\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b'\u0010%R\u001a\u0010\u000f\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b+\u0010*R\u001a\u0010\u001a\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010,\u001a\u0004\b-\u0010.R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b/\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102R\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u00105R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b6\u00102R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b7\u00102R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b8\u0010.R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b9\u00105R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b:\u00102R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b;\u00102"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "", "", "content", "", "width", "maxWidth", "height", "verticalInset", "horizontalInset", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "verticalAlignment", "horizontalAlignment", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "displayAnimation", "dismissAnimation", "backdropColor", "", "backdropOpacity", "cornerRadius", "", "shouldTakeOverUi", "", "assetMap", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "gestureMap", "fitToContent", "<init>", "(Ljava/lang/String;IIIIILcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;Ljava/lang/String;FFZLjava/util/Map;Ljava/util/Map;Z)V", "Ljava/util/Map;", "getAssetMap", "()Ljava/util/Map;", "Ljava/lang/String;", "getBackdropColor", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "getBackdropOpacity", "()F", "getContent", "getCornerRadius", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "getDismissAnimation", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "getDisplayAnimation", "Z", "getFitToContent", "()Z", "getGestureMap", "I", "getHeight", "()I", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "getHorizontalAlignment", "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "getHorizontalInset", "getMaxWidth", "getShouldTakeOverUi", "getVerticalAlignment", "getVerticalInset", "getWidth", "Builder", "MessageAlignment", "MessageAnimation", "MessageGesture"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InAppMessageSettings {
    public static final int $stable = 8;
    private final Map<String, String> assetMap;
    private final String backdropColor;
    private final float backdropOpacity;
    private final String content;
    private final float cornerRadius;
    private final MessageAnimation dismissAnimation;
    private final MessageAnimation displayAnimation;
    private final boolean fitToContent;
    private final Map<MessageGesture, String> gestureMap;
    private final int height;
    private final MessageAlignment horizontalAlignment;
    private final int horizontalInset;
    private final int maxWidth;
    private final boolean shouldTakeOverUi;
    private final MessageAlignment verticalAlignment;
    private final int verticalInset;
    private final int width;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "LEFT", "RIGHT", "TOP", "BOTTOM"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MessageAlignment {
        CENTER,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "LEFT", "RIGHT", "TOP", "BOTTOM", "CENTER", "FADE"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MessageAnimation {
        NONE,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        CENTER,
        FADE
    }

    private InAppMessageSettings(String str, int i, int i2, int i3, int i4, int i5, MessageAlignment messageAlignment, MessageAlignment messageAlignment2, MessageAnimation messageAnimation, MessageAnimation messageAnimation2, String str2, float f, float f2, boolean z, Map<String, String> map, Map<MessageGesture, String> map2, boolean z2) {
        this.content = str;
        this.width = i;
        this.maxWidth = i2;
        this.height = i3;
        this.verticalInset = i4;
        this.horizontalInset = i5;
        this.verticalAlignment = messageAlignment;
        this.horizontalAlignment = messageAlignment2;
        this.displayAnimation = messageAnimation;
        this.dismissAnimation = messageAnimation2;
        this.backdropColor = str2;
        this.backdropOpacity = f;
        this.cornerRadius = f2;
        this.shouldTakeOverUi = z;
        this.assetMap = map;
        this.gestureMap = map2;
        this.fitToContent = z2;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "", "", "gestureName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "SWIPE_UP", "SWIPE_DOWN", "SWIPE_LEFT", "SWIPE_RIGHT", "TAP_BACKGROUND"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MessageGesture {
        SWIPE_UP("swipeUp"),
        SWIPE_DOWN("swipeDown"),
        SWIPE_LEFT("swipeLeft"),
        SWIPE_RIGHT("swipeRight"),
        TAP_BACKGROUND("tapBackground");


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Map<String, MessageGesture> gestureToEnumMap;
        private final String gestureName;

        MessageGesture(String str) {
            this.gestureName = str;
        }

        static {
            MessageGesture[] messageGestureArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(messageGestureArrValues.length), 16));
            for (MessageGesture messageGesture : messageGestureArrValues) {
                linkedHashMap.put(messageGesture.gestureName, messageGesture);
            }
            gestureToEnumMap = linkedHashMap;
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture$Companion;", "", "<init>", "()V", "", "gestureName", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "getGestureForName$core_phoneRelease", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "", "gestureToEnumMap", "Ljava/util/Map;"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final MessageGesture getGestureForName$core_phoneRelease(String gestureName) {
                Intrinsics.checkNotNullParameter(gestureName, "");
                return (MessageGesture) MessageGesture.gestureToEnumMap.get(gestureName);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0016\u0010\u0007J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u0019J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001f¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u001a¢\u0006\u0004\b$\u0010\u001cJ\u0015\u0010%\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010\u0019J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010\u0019R\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0016\u0010\u000b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0016\u0010\u0010\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010,R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00050'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010/R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0016\u0010\u001d\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0016\u0010\u001e\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010,R\u0016\u0010$\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00100R\u0016\u0010%\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010/R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010/"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "", "<init>", "()V", "", "", "assetMap", "(Ljava/util/Map;)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "", "backdropOpacity", "(F)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "content", "cornerRadius", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "dismissAnimation", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "displayAnimation", "gestureMap", "", "height", "(I)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "horizontalAlignment", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "horizontalInset", "maxWidth", "", "fitToContent", "shouldFitToContent", "(Z)Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder;", "shouldTakeOverUi", "verticalAlignment", "verticalInset", "width", "", "Ljava/util/Map;", CoreConstants.Wrapper.Type.FLUTTER, "Ljava/lang/String;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "Z", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "gestures", "I", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private float backdropOpacity;
        private float cornerRadius;
        private boolean fitToContent;
        private int horizontalInset;
        private boolean shouldTakeOverUi;
        private int verticalInset;
        private static final Companion Companion = new Companion(null);
        public static final int $stable = 8;
        private String content = "";
        private int width = 100;
        private int maxWidth = Integer.MAX_VALUE;
        private int height = 100;
        private MessageAlignment verticalAlignment = MessageAlignment.CENTER;
        private MessageAlignment horizontalAlignment = MessageAlignment.CENTER;
        private MessageAnimation displayAnimation = MessageAnimation.NONE;
        private MessageAnimation dismissAnimation = MessageAnimation.NONE;
        private String backgroundColor = "#000000";
        private Map<String, String> assetMap = new LinkedHashMap();
        private Map<MessageGesture, String> gestures = new LinkedHashMap();

        public final Builder content(String content) {
            Intrinsics.checkNotNullParameter(content, "");
            this.content = content;
            return this;
        }

        public final Builder width(int width) {
            this.width = Companion.clipToPercent$default(Companion, width, false, 2, null);
            return this;
        }

        public final Builder maxWidth(int maxWidth) {
            this.maxWidth = maxWidth;
            return this;
        }

        public final Builder height(int height) {
            this.height = Companion.clipToPercent$default(Companion, height, false, 2, null);
            return this;
        }

        public final Builder verticalInset(int verticalInset) {
            this.verticalInset = Companion.clipToPercent(verticalInset, true);
            return this;
        }

        public final Builder horizontalInset(int horizontalInset) {
            this.horizontalInset = Companion.clipToPercent(horizontalInset, true);
            return this;
        }

        public final Builder verticalAlignment(MessageAlignment verticalAlignment) {
            Intrinsics.checkNotNullParameter(verticalAlignment, "");
            this.verticalAlignment = verticalAlignment;
            return this;
        }

        public final Builder horizontalAlignment(MessageAlignment horizontalAlignment) {
            Intrinsics.checkNotNullParameter(horizontalAlignment, "");
            this.horizontalAlignment = horizontalAlignment;
            return this;
        }

        public final Builder displayAnimation(MessageAnimation displayAnimation) {
            Intrinsics.checkNotNullParameter(displayAnimation, "");
            this.displayAnimation = displayAnimation;
            return this;
        }

        public final Builder dismissAnimation(MessageAnimation dismissAnimation) {
            Intrinsics.checkNotNullParameter(dismissAnimation, "");
            this.dismissAnimation = dismissAnimation;
            return this;
        }

        public final Builder backgroundColor(String backgroundColor) {
            Intrinsics.checkNotNullParameter(backgroundColor, "");
            this.backgroundColor = backgroundColor;
            return this;
        }

        public final Builder backdropOpacity(float backdropOpacity) {
            this.backdropOpacity = backdropOpacity;
            return this;
        }

        public final Builder cornerRadius(float cornerRadius) {
            this.cornerRadius = cornerRadius;
            return this;
        }

        public final Builder shouldTakeOverUi(boolean shouldTakeOverUi) {
            this.shouldTakeOverUi = shouldTakeOverUi;
            return this;
        }

        public final Builder shouldFitToContent(boolean fitToContent) {
            this.fitToContent = fitToContent;
            return this;
        }

        public final Builder assetMap(Map<String, String> assetMap) {
            Intrinsics.checkNotNullParameter(assetMap, "");
            this.assetMap = MapsKt.toMutableMap(assetMap);
            return this;
        }

        public final Builder gestureMap(Map<String, String> gestureMap) {
            Intrinsics.checkNotNullParameter(gestureMap, "");
            for (Map.Entry<String, String> entry : gestureMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                MessageGesture gestureForName$core_phoneRelease = MessageGesture.INSTANCE.getGestureForName$core_phoneRelease(key);
                if (gestureForName$core_phoneRelease != null) {
                    this.gestures.put(gestureForName$core_phoneRelease, value);
                }
            }
            return this;
        }

        public final InAppMessageSettings build() {
            return new InAppMessageSettings(this.content, this.width, this.maxWidth, this.height, this.verticalInset, this.horizontalInset, this.verticalAlignment, this.horizontalAlignment, this.displayAnimation, this.dismissAnimation, this.backgroundColor, this.backdropOpacity, this.cornerRadius, this.shouldTakeOverUi, this.assetMap, this.gestures, this.fitToContent, null);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$Builder$Companion;", "", "<init>", "()V", "", "toClip", "", "allowNegative", "clipToPercent", "(IZ)I"}, k = 1, mv = {1, 5, 1}, xi = 48)
        static final class Companion {
            public final int clipToPercent(int toClip, boolean allowNegative) {
                if (!allowNegative && toClip <= 0) {
                    return 0;
                }
                int i = -100;
                if (toClip > -100) {
                    i = 100;
                    if (toClip < 100) {
                        return toClip;
                    }
                }
                return i;
            }

            private Companion() {
            }

            public static /* synthetic */ int clipToPercent$default(Companion companion, int i, boolean z, int i2, Object obj) {
                if ((i2 & 2) != 0) {
                    z = false;
                }
                return companion.clipToPercent(i, z);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getVerticalInset() {
        return this.verticalInset;
    }

    public final MessageAlignment getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public final boolean getShouldTakeOverUi() {
        return this.shouldTakeOverUi;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final int getHorizontalInset() {
        return this.horizontalInset;
    }

    public final MessageAlignment getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Map<MessageGesture, String> getGestureMap() {
        return this.gestureMap;
    }

    public final boolean getFitToContent() {
        return this.fitToContent;
    }

    public final MessageAnimation getDisplayAnimation() {
        return this.displayAnimation;
    }

    public final MessageAnimation getDismissAnimation() {
        return this.dismissAnimation;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getContent() {
        return this.content;
    }

    public final float getBackdropOpacity() {
        return this.backdropOpacity;
    }

    public final String getBackdropColor() {
        return this.backdropColor;
    }

    public final Map<String, String> getAssetMap() {
        return this.assetMap;
    }

    public /* synthetic */ InAppMessageSettings(String str, int i, int i2, int i3, int i4, int i5, MessageAlignment messageAlignment, MessageAlignment messageAlignment2, MessageAnimation messageAnimation, MessageAnimation messageAnimation2, String str2, float f, float f2, boolean z, Map map, Map map2, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, messageAlignment, messageAlignment2, messageAnimation, messageAnimation2, str2, f, f2, z, map, map2, z2);
    }
}
