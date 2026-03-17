package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
final class FieldInfo implements Comparable<FieldInfo> {
    final boolean ArtificialStackFrames;
    final Field ColorUtils;
    final int ColorUtilsCompanion;
    final Field FlutterError;
    final boolean IsEnabledMessage;
    final Internal.EnumVerifier IsEnabledMessageCompanion;
    final Object Messages_gKt;
    final Class<?> ToggleMessage;
    final Class<?> ToggleMessageCompanion;
    final Field WakelockPlusApi;
    final FieldType WakelockPlusApiCodec;
    final OneofInfo WakelockPlusApiCompanion;
    final int WakelockPlusApiCompanioncodec2;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(FieldInfo fieldInfo) {
        return this.ColorUtilsCompanion - fieldInfo.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.FieldInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[FieldType.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
        private Builder() {
        }
    }
}
