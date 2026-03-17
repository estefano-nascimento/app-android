package com.xpinc.soma.retry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/xpinc/soma/retry/TextPosition;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextPosition {
    private static final /* synthetic */ EnumEntries ColorUtils;
    public static final TextPosition ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final TextPosition FlutterError;
    public static final TextPosition IsEnabledMessage;
    private static final /* synthetic */ TextPosition[] IsEnabledMessageCompanion;

    private TextPosition(String str, int i) {
    }

    static {
        TextPosition textPosition = new TextPosition("START", 0);
        IsEnabledMessage = textPosition;
        TextPosition textPosition2 = new TextPosition("CENTER", 1);
        ColorUtilsCompanion = textPosition2;
        TextPosition textPosition3 = new TextPosition("END", 2);
        FlutterError = textPosition3;
        TextPosition[] textPositionArr = {textPosition, textPosition2, textPosition3};
        IsEnabledMessageCompanion = textPositionArr;
        ColorUtils = EnumEntriesKt.enumEntries(textPositionArr);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/retry/TextPosition$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/retry/TextPosition;", "ColorUtils", "(I)Lcom/xpinc/soma/retry/TextPosition;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TextPosition ColorUtils(int p0) {
            TextPosition textPosition = TextPosition.values()[p0];
            return textPosition == null ? TextPosition.IsEnabledMessage : textPosition;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TextPosition valueOf(String str) {
        return (TextPosition) Enum.valueOf(TextPosition.class, str);
    }

    public static TextPosition[] values() {
        return (TextPosition[]) IsEnabledMessageCompanion.clone();
    }
}
