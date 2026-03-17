package com.xpinc.soma.stepper.models;

import com.xpinc.soma.stepper.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "", "", "theme", "<init>", "(Ljava/lang/String;II)V", "", "isDone", "()Z", "isInProgress", "isNext", "isWarning", "isError", "isSkeleton", "I", "getTheme", "()I", "Companion", "DONE", "IN_PROGRESS", "NEXT", "WARNING", "ERROR", "SKELETON"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStepStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SomaStepStatus[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int theme;
    public static final SomaStepStatus DONE = new SomaStepStatus("DONE", 0, R.style.ColorUtilsCompanion);
    public static final SomaStepStatus IN_PROGRESS = new SomaStepStatus("IN_PROGRESS", 1, R.style.FlutterError);
    public static final SomaStepStatus NEXT = new SomaStepStatus("NEXT", 2, R.style.ColorUtils);
    public static final SomaStepStatus WARNING = new SomaStepStatus("WARNING", 3, R.style.WakelockPlusApiCompanion);
    public static final SomaStepStatus ERROR = new SomaStepStatus("ERROR", 4, R.style.IsEnabledMessageCompanion);
    public static final SomaStepStatus SKELETON = new SomaStepStatus("SKELETON", 5, R.style.ToggleMessageCompanion);

    private SomaStepStatus(String str, int i, int i2) {
        this.theme = i2;
    }

    static {
        SomaStepStatus[] somaStepStatusArr$values = $values();
        $VALUES = somaStepStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(somaStepStatusArr$values);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepStatus$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "ColorUtils", "(Ljava/lang/String;)Lcom/xpinc/soma/stepper/models/SomaStepStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static SomaStepStatus ColorUtils(String p0) {
            SomaStepStatus somaStepStatus;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaStepStatus[] somaStepStatusArrValues = SomaStepStatus.values();
            int length = somaStepStatusArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    somaStepStatus = null;
                    break;
                }
                somaStepStatus = somaStepStatusArrValues[i];
                String lowerCase = somaStepStatus.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                if (Intrinsics.areEqual(lowerCase, p0)) {
                    break;
                }
                i++;
            }
            return somaStepStatus == null ? SomaStepStatus.DONE : somaStepStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaStepStatus valueOf(String str) {
        return (SomaStepStatus) Enum.valueOf(SomaStepStatus.class, str);
    }

    public static SomaStepStatus[] values() {
        return (SomaStepStatus[]) $VALUES.clone();
    }

    public final boolean isWarning() {
        return this == WARNING;
    }

    public final boolean isSkeleton() {
        return this == SKELETON;
    }

    public final boolean isNext() {
        return this == NEXT;
    }

    public final boolean isInProgress() {
        return this == IN_PROGRESS;
    }

    public final boolean isError() {
        return this == ERROR;
    }

    public final boolean isDone() {
        return this == DONE;
    }

    public final int getTheme() {
        return this.theme;
    }

    public static EnumEntries<SomaStepStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ SomaStepStatus[] $values() {
        return new SomaStepStatus[]{DONE, IN_PROGRESS, NEXT, WARNING, ERROR, SKELETON};
    }
}
