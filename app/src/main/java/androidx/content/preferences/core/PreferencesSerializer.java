package androidx.content.preferences.core;

import androidx.content.core.CorruptionException;
import androidx.content.core.Serializer;
import androidx.content.preferences.PreferencesMapCompat;
import androidx.content.preferences.PreferencesProto;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.protobuf.Internal;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0007X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/preferences/core/PreferencesSerializer;", "Landroidx/datastore/core/Serializer;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "()V", "Ljava/io/InputStream;", "p0", "ColorUtilsCompanion", "(Ljava/io/InputStream;)Ljava/lang/Object;", "", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PreferencesSerializer implements Serializer<Preferences> {
    public static final PreferencesSerializer INSTANCE = new PreferencesSerializer();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final String FlutterError = "preferences_pb";

    private PreferencesSerializer() {
    }

    @Override // androidx.content.core.Serializer
    public final /* synthetic */ Object ColorUtilsCompanion(Preferences preferences, OutputStream outputStream) throws IOException {
        PreferencesProto.Value valueFlutterError;
        Map<Preferences.Key<?>, Object> mapIsEnabledMessageCompanion = preferences.IsEnabledMessageCompanion();
        PreferencesProto.PreferenceMap.Builder builderColorUtils = PreferencesProto.PreferenceMap.ColorUtils();
        for (Map.Entry<Preferences.Key<?>, Object> entry : mapIsEnabledMessageCompanion.entrySet()) {
            Preferences.Key<?> key = entry.getKey();
            Object value = entry.getValue();
            String flutterError = key.getFlutterError();
            if (value instanceof Boolean) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().ColorUtilsCompanion(((Boolean) value).booleanValue()).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof Float) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().ColorUtilsCompanion(((Number) value).floatValue()).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof Double) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().IsEnabledMessage(((Number) value).doubleValue()).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof Integer) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().IsEnabledMessage(((Number) value).intValue()).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof Long) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().ColorUtilsCompanion(((Number) value).longValue()).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof String) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().IsEnabledMessageCompanion((String) value).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else if (value instanceof Set) {
                valueFlutterError = PreferencesProto.Value.ColorUtilsCompanion().ColorUtils(PreferencesProto.StringSet.ColorUtilsCompanion().IsEnabledMessage((Set) value)).FlutterError();
                Intrinsics.checkNotNullExpressionValue(valueFlutterError, "");
            } else {
                throw new IllegalStateException(Intrinsics.stringPlus("PreferencesSerializer does not support type: ", value.getClass().getName()));
            }
            builderColorUtils.FlutterError(flutterError, valueFlutterError);
        }
        builderColorUtils.FlutterError().IsEnabledMessageCompanion(outputStream);
        return Unit.INSTANCE;
    }

    @Override // androidx.content.core.Serializer
    public final Object ColorUtilsCompanion(InputStream p0) throws IOException {
        PreferencesProto.StringSet stringSetColorUtils;
        String str;
        PreferencesProto.PreferenceMap preferenceMapFlutterError = PreferencesMapCompat.INSTANCE.FlutterError(p0);
        MutablePreferences mutablePreferencesColorUtilsCompanion = PreferencesFactory.ColorUtilsCompanion(new Preferences.Pair[0]);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(preferenceMapFlutterError.preferences_);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "");
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            String str2 = (String) entry.getKey();
            PreferencesProto.Value value = (PreferencesProto.Value) entry.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "");
            Intrinsics.checkNotNullExpressionValue(value, "");
            PreferencesProto.Value.ValueCase valueCaseColorUtilsCompanion = PreferencesProto.Value.ValueCase.ColorUtilsCompanion(value.valueCase_);
            switch (valueCaseColorUtilsCompanion == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueCaseColorUtilsCompanion.ordinal()]) {
                case -1:
                    throw new CorruptionException("Value case is null.", null, 2, null);
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    Preferences.Key<Boolean> keyColorUtils = PreferencesKeys.ColorUtils(str2);
                    Boolean boolValueOf = Boolean.valueOf(value.valueCase_ == 1 ? ((Boolean) value.value_).booleanValue() : false);
                    Intrinsics.checkNotNullParameter(keyColorUtils, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyColorUtils, boolValueOf);
                    break;
                case 2:
                    Preferences.Key<Float> keyColorUtilsCompanion = PreferencesKeys.ColorUtilsCompanion(str2);
                    Float fValueOf = Float.valueOf(value.valueCase_ == 2 ? ((Float) value.value_).floatValue() : 0.0f);
                    Intrinsics.checkNotNullParameter(keyColorUtilsCompanion, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyColorUtilsCompanion, fValueOf);
                    break;
                case 3:
                    Preferences.Key<Double> keyFlutterError = PreferencesKeys.FlutterError(str2);
                    Double dValueOf = Double.valueOf(value.valueCase_ == 7 ? ((Double) value.value_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    Intrinsics.checkNotNullParameter(keyFlutterError, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyFlutterError, dValueOf);
                    break;
                case 4:
                    Preferences.Key<Integer> keyIsEnabledMessageCompanion = PreferencesKeys.IsEnabledMessageCompanion(str2);
                    Integer numValueOf = Integer.valueOf(value.valueCase_ == 3 ? ((Integer) value.value_).intValue() : 0);
                    Intrinsics.checkNotNullParameter(keyIsEnabledMessageCompanion, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyIsEnabledMessageCompanion, numValueOf);
                    break;
                case 5:
                    Preferences.Key<Long> keyIsEnabledMessage = PreferencesKeys.IsEnabledMessage(str2);
                    Long lValueOf = Long.valueOf(value.valueCase_ == 4 ? ((Long) value.value_).longValue() : 0L);
                    Intrinsics.checkNotNullParameter(keyIsEnabledMessage, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyIsEnabledMessage, lValueOf);
                    break;
                case 6:
                    Preferences.Key<String> keyMessages_gKt = PreferencesKeys.Messages_gKt(str2);
                    if (value.valueCase_ != 5) {
                        str = "";
                    } else {
                        str = (String) value.value_;
                    }
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    Intrinsics.checkNotNullParameter(keyMessages_gKt, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyMessages_gKt, str);
                    break;
                case 7:
                    Preferences.Key<Set<String>> keyToggleMessageCompanion = PreferencesKeys.ToggleMessageCompanion(str2);
                    if (value.valueCase_ == 6) {
                        stringSetColorUtils = (PreferencesProto.StringSet) value.value_;
                    } else {
                        stringSetColorUtils = PreferencesProto.StringSet.ColorUtils();
                    }
                    Internal.ProtobufList<String> protobufList = stringSetColorUtils.strings_;
                    Intrinsics.checkNotNullExpressionValue(protobufList, "");
                    Set set = CollectionsKt.toSet(protobufList);
                    Intrinsics.checkNotNullParameter(keyToggleMessageCompanion, "");
                    mutablePreferencesColorUtilsCompanion.IsEnabledMessage(keyToggleMessageCompanion, set);
                    break;
                case 8:
                    throw new CorruptionException("Value not set.", null, 2, null);
            }
        }
        return new MutablePreferences(MapsKt.toMutableMap(mutablePreferencesColorUtilsCompanion.IsEnabledMessageCompanion()), true);
    }

    @Override // androidx.content.core.Serializer
    public final /* synthetic */ Preferences IsEnabledMessage() {
        return PreferencesFactory.FlutterError();
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreferencesProto.Value.ValueCase.values().length];
            iArr[PreferencesProto.Value.ValueCase.BOOLEAN.ordinal()] = 1;
            iArr[PreferencesProto.Value.ValueCase.FLOAT.ordinal()] = 2;
            iArr[PreferencesProto.Value.ValueCase.DOUBLE.ordinal()] = 3;
            iArr[PreferencesProto.Value.ValueCase.INTEGER.ordinal()] = 4;
            iArr[PreferencesProto.Value.ValueCase.LONG.ordinal()] = 5;
            iArr[PreferencesProto.Value.ValueCase.STRING.ordinal()] = 6;
            iArr[PreferencesProto.Value.ValueCase.STRING_SET.ordinal()] = 7;
            iArr[PreferencesProto.Value.ValueCase.VALUE_NOT_SET.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static String IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
