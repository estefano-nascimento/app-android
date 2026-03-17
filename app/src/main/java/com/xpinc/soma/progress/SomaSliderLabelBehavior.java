package com.xpinc.soma.progress;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ColorUtilsCompanion", "I", "IsEnabledMessage", "Companion", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaSliderLabelBehavior {
    public static final SomaSliderLabelBehavior ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SomaSliderLabelBehavior FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    public static final SomaSliderLabelBehavior IsEnabledMessageCompanion;
    private static final /* synthetic */ SomaSliderLabelBehavior[] WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final int IsEnabledMessage;

    private SomaSliderLabelBehavior(String str, int i, int i2) {
        this.IsEnabledMessage = i2;
    }

    static {
        SomaSliderLabelBehavior somaSliderLabelBehavior = new SomaSliderLabelBehavior("FLOATING", 0, 0);
        IsEnabledMessageCompanion = somaSliderLabelBehavior;
        SomaSliderLabelBehavior somaSliderLabelBehavior2 = new SomaSliderLabelBehavior("WITHIN_BOUNDS", 1, 1);
        FlutterError = somaSliderLabelBehavior2;
        SomaSliderLabelBehavior somaSliderLabelBehavior3 = new SomaSliderLabelBehavior("GONE", 2, 2);
        ColorUtils = somaSliderLabelBehavior3;
        SomaSliderLabelBehavior[] somaSliderLabelBehaviorArr = {somaSliderLabelBehavior, somaSliderLabelBehavior2, somaSliderLabelBehavior3};
        WakelockPlusApi = somaSliderLabelBehaviorArr;
        IsEnabledMessage = EnumEntriesKt.enumEntries(somaSliderLabelBehaviorArr);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/progress/SomaSliderLabelBehavior$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;", "IsEnabledMessage", "(I)Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static SomaSliderLabelBehavior IsEnabledMessage(int p0) {
            if (p0 == 0) {
                return SomaSliderLabelBehavior.IsEnabledMessageCompanion;
            }
            if (p0 == 1) {
                return SomaSliderLabelBehavior.FlutterError;
            }
            if (p0 != 2) {
                return null;
            }
            return SomaSliderLabelBehavior.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaSliderLabelBehavior valueOf(String str) {
        return (SomaSliderLabelBehavior) Enum.valueOf(SomaSliderLabelBehavior.class, str);
    }

    public static SomaSliderLabelBehavior[] values() {
        return (SomaSliderLabelBehavior[]) WakelockPlusApi.clone();
    }
}
