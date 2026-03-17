package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "horizontalAlignment", "", "offsetPercent", "Landroidx/compose/ui/unit/Dp;", "screenWidthDp", "getHorizontalOffset-sI9pFWI$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;IF)F", "getHorizontalOffset", "verticalAlignment", "screenHeightDp", "getVerticalOffset-sI9pFWI$core_phoneRelease", "getVerticalOffset"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessageOffsetMapper {
    public static final MessageOffsetMapper INSTANCE = new MessageOffsetMapper();

    private MessageOffsetMapper() {
    }

    /* JADX INFO: renamed from: getHorizontalOffset-sI9pFWI$core_phoneRelease, reason: not valid java name */
    public final float m530getHorizontalOffsetsI9pFWI$core_phoneRelease(InAppMessageSettings.MessageAlignment horizontalAlignment, int offsetPercent, float screenWidthDp) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "");
        float fFlutterError = Dp.FlutterError((offsetPercent * screenWidthDp) / 100.0f);
        int i = WhenMappings.$EnumSwitchMapping$0[horizontalAlignment.ordinal()];
        if (i == 1) {
            return fFlutterError;
        }
        if (i == 2) {
            return Dp.FlutterError(-fFlutterError);
        }
        if (i == 3) {
            return Dp.FlutterError(0.0f);
        }
        return Dp.FlutterError(0.0f);
    }

    /* JADX INFO: renamed from: getVerticalOffset-sI9pFWI$core_phoneRelease, reason: not valid java name */
    public final float m531getVerticalOffsetsI9pFWI$core_phoneRelease(InAppMessageSettings.MessageAlignment verticalAlignment, int offsetPercent, float screenHeightDp) {
        Intrinsics.checkNotNullParameter(verticalAlignment, "");
        float fFlutterError = Dp.FlutterError((offsetPercent * screenHeightDp) / 100.0f);
        int i = WhenMappings.$EnumSwitchMapping$0[verticalAlignment.ordinal()];
        if (i != 3) {
            if (i == 4) {
                return fFlutterError;
            }
            if (i == 5) {
                return Dp.FlutterError(-fFlutterError);
            }
        }
        return Dp.FlutterError(0.0f);
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InAppMessageSettings.MessageAlignment.values().length];
            try {
                iArr[InAppMessageSettings.MessageAlignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InAppMessageSettings.MessageAlignment.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
