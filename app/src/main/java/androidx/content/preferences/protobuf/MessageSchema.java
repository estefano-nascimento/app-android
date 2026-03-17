package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ArrayDecoders;
import androidx.content.preferences.protobuf.ByteString;
import androidx.content.preferences.protobuf.FieldSet;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.WireFormat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class MessageSchema<T> implements Schema<T> {
    private static final int[] FlutterError = new int[0];
    private static final Unsafe IsEnabledMessage = UnsafeUtil.ColorUtils();
    private final Object[] ArtificialStackFrames;
    private final int[] ColorUtils;
    final MessageLite ColorUtilsCompanion;
    private final UnknownFieldSchema<?, ?> ICustomTabsCallback;
    private final boolean ICustomTabsCallbackDefault;
    final NewInstanceSchema IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private final int[] ToggleMessage;
    private final ExtensionSchema<?> ToggleMessageCompanion;
    private final ListFieldSchema WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private final int WakelockPlusApiCompanion;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MapFieldSchema WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final int WakelockPlusApiCompanioncodec2;
    private final boolean _BOUNDARY;
    private final int _CREATION;

    private static long ColorUtils(int i) {
        return i & 1048575;
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, boolean z, boolean z2, int[] iArr2, int i3, int i4, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.ColorUtils = iArr;
        this.ArtificialStackFrames = objArr;
        this.WakelockPlusApiCodec = i;
        this.WakelockPlusApiCompanioncodec2 = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = messageLite instanceof GeneratedMessageLite;
        this.ICustomTabsCallbackDefault = z;
        this.Messages_gKt = extensionSchema != null && extensionSchema.IsEnabledMessageCompanion(messageLite);
        this._BOUNDARY = z2;
        this.ToggleMessage = iArr2;
        this.WakelockPlusApiCompanion = i3;
        this._CREATION = i4;
        this.IsEnabledMessageCompanion = newInstanceSchema;
        this.WakelockPlusApi = listFieldSchema;
        this.ICustomTabsCallback = unknownFieldSchema;
        this.ToggleMessageCompanion = extensionSchema;
        this.ColorUtilsCompanion = messageLite;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mapFieldSchema;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <T> androidx.content.preferences.protobuf.MessageSchema<T> ColorUtils(androidx.content.preferences.protobuf.MessageInfo r42, androidx.content.preferences.protobuf.NewInstanceSchema r43, androidx.content.preferences.protobuf.ListFieldSchema r44, androidx.content.preferences.protobuf.UnknownFieldSchema<?, ?> r45, androidx.content.preferences.protobuf.ExtensionSchema<?> r46, androidx.content.preferences.protobuf.MapFieldSchema r47) {
        /*
            Method dump skipped, instruction units count: 1609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.ColorUtils(androidx.datastore.preferences.protobuf.MessageInfo, androidx.datastore.preferences.protobuf.NewInstanceSchema, androidx.datastore.preferences.protobuf.ListFieldSchema, androidx.datastore.preferences.protobuf.UnknownFieldSchema, androidx.datastore.preferences.protobuf.ExtensionSchema, androidx.datastore.preferences.protobuf.MapFieldSchema):androidx.datastore.preferences.protobuf.MessageSchema");
    }

    private static Field IsEnabledMessage(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sb = new StringBuilder("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(cls.getName());
            sb.append(" not found. Known fields are ");
            sb.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sb.toString());
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final T FlutterError() {
        return (T) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final boolean IsEnabledMessageCompanion(T t, T t2) {
        boolean zIsEnabledMessageCompanion;
        int length = this.ColorUtils.length;
        for (int i = 0; i < length; i += 3) {
            int[] iArr = this.ColorUtils;
            int i2 = iArr[i + 1];
            long j = i2 & 1048575;
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || Double.doubleToLongBits(UnsafeUtil.ToggleMessageCompanion(t, j)) != Double.doubleToLongBits(UnsafeUtil.ToggleMessageCompanion(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || Float.floatToIntBits(UnsafeUtil.ToggleMessage(t, j)) != Float.floatToIntBits(UnsafeUtil.ToggleMessage(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.WakelockPlusApiCompanion(t, j) != UnsafeUtil.WakelockPlusApiCompanion(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.WakelockPlusApiCompanion(t, j) != UnsafeUtil.WakelockPlusApiCompanion(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.WakelockPlusApiCompanion(t, j) != UnsafeUtil.WakelockPlusApiCompanion(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.FlutterError(t, j) != UnsafeUtil.FlutterError(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || !SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || !SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || !SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.WakelockPlusApiCompanion(t, j) != UnsafeUtil.WakelockPlusApiCompanion(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.Messages_gKt(t, j) != UnsafeUtil.Messages_gKt(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || UnsafeUtil.WakelockPlusApiCompanion(t, j) != UnsafeUtil.WakelockPlusApiCompanion(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (ColorUtils((Object) t, i) != ColorUtils((Object) t2, i) || !SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zIsEnabledMessageCompanion = SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j));
                    break;
                case 50:
                    zIsEnabledMessageCompanion = SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    if (UnsafeUtil.Messages_gKt(t, j2) != UnsafeUtil.Messages_gKt(t2, j2) || !SchemaUtil.IsEnabledMessageCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zIsEnabledMessageCompanion) {
                return false;
            }
        }
        if (!this.ICustomTabsCallback.FlutterError(t).equals(this.ICustomTabsCallback.FlutterError(t2))) {
            return false;
        }
        if (this.Messages_gKt) {
            return this.ToggleMessageCompanion.IsEnabledMessage(t).equals(this.ToggleMessageCompanion.IsEnabledMessage(t2));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0216  */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtilsCompanion(T r9) {
        /*
            Method dump skipped, instruction units count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.ColorUtilsCompanion(java.lang.Object):int");
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void ColorUtils(T t, T t2) {
        int i = 0;
        while (true) {
            int[] iArr = this.ColorUtils;
            if (i >= iArr.length) {
                if (this.ICustomTabsCallbackDefault) {
                    return;
                }
                SchemaUtil.ColorUtils(this.ICustomTabsCallback, t, t2);
                if (this.Messages_gKt) {
                    SchemaUtil.IsEnabledMessage(this.ToggleMessageCompanion, t, t2);
                    return;
                }
                return;
            }
            int i2 = iArr[i + 1];
            long j = i2 & 1048575;
            int i3 = iArr[i];
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils(t, j, UnsafeUtil.ToggleMessageCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 1:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtilsCompanion(t, j, UnsafeUtil.ToggleMessage(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 2:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.IsEnabledMessageCompanion(t, j, UnsafeUtil.WakelockPlusApiCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 3:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.IsEnabledMessageCompanion(t, j, UnsafeUtil.WakelockPlusApiCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 4:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 5:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.IsEnabledMessageCompanion(t, j, UnsafeUtil.WakelockPlusApiCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 6:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 7:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.FlutterError(t, j, UnsafeUtil.FlutterError(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 8:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtilsCompanion(t, j, UnsafeUtil.WakelockPlusApi(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 9:
                    IsEnabledMessage(t, t2, i);
                    break;
                case 10:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtilsCompanion(t, j, UnsafeUtil.WakelockPlusApi(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 11:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 12:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 13:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 14:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.IsEnabledMessageCompanion(t, j, UnsafeUtil.WakelockPlusApiCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 15:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.ColorUtils((Object) t, j, UnsafeUtil.Messages_gKt(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 16:
                    if (ColorUtils((Object) t2, i)) {
                        UnsafeUtil.IsEnabledMessageCompanion(t, j, UnsafeUtil.WakelockPlusApiCompanion(t2, j));
                        ColorUtilsCompanion((Object) t, i);
                    }
                    break;
                case 17:
                    IsEnabledMessage(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.WakelockPlusApi.FlutterError(t, t2, j);
                    break;
                case 50:
                    SchemaUtil.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (IsEnabledMessage(t2, i3, i)) {
                        UnsafeUtil.ColorUtilsCompanion(t, j, UnsafeUtil.WakelockPlusApi(t2, j));
                        UnsafeUtil.ColorUtils((Object) t, this.ColorUtils[i + 2] & 1048575, i3);
                    }
                    break;
                case 60:
                    IsEnabledMessageCompanion(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (IsEnabledMessage(t2, i3, i)) {
                        UnsafeUtil.ColorUtilsCompanion(t, j, UnsafeUtil.WakelockPlusApi(t2, j));
                        UnsafeUtil.ColorUtils((Object) t, this.ColorUtils[i + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    IsEnabledMessageCompanion(t, t2, i);
                    break;
            }
            i += 3;
        }
    }

    private void IsEnabledMessage(T t, T t2, int i) {
        long j = this.ColorUtils[i + 1] & 1048575;
        if (ColorUtils((Object) t2, i)) {
            Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(t, j);
            Object objWakelockPlusApi2 = UnsafeUtil.WakelockPlusApi(t2, j);
            if (objWakelockPlusApi != null && objWakelockPlusApi2 != null) {
                UnsafeUtil.ColorUtilsCompanion(t, j, Internal.IsEnabledMessage(objWakelockPlusApi, objWakelockPlusApi2));
                ColorUtilsCompanion((Object) t, i);
            } else if (objWakelockPlusApi2 != null) {
                UnsafeUtil.ColorUtilsCompanion(t, j, objWakelockPlusApi2);
                ColorUtilsCompanion((Object) t, i);
            }
        }
    }

    private void IsEnabledMessageCompanion(T t, T t2, int i) {
        int[] iArr = this.ColorUtils;
        int i2 = iArr[i + 1];
        int i3 = iArr[i];
        long j = i2 & 1048575;
        if (IsEnabledMessage(t2, i3, i)) {
            Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(t, j);
            Object objWakelockPlusApi2 = UnsafeUtil.WakelockPlusApi(t2, j);
            if (objWakelockPlusApi != null && objWakelockPlusApi2 != null) {
                UnsafeUtil.ColorUtilsCompanion(t, j, Internal.IsEnabledMessage(objWakelockPlusApi, objWakelockPlusApi2));
                UnsafeUtil.ColorUtils((Object) t, this.ColorUtils[i + 2] & 1048575, i3);
            } else if (objWakelockPlusApi2 != null) {
                UnsafeUtil.ColorUtilsCompanion(t, j, objWakelockPlusApi2);
                UnsafeUtil.ColorUtils((Object) t, this.ColorUtils[i + 2] & 1048575, i3);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.content.preferences.protobuf.Schema
    public final int FlutterError(T t) {
        int i;
        int i2;
        int iColorUtils;
        int iIsEnabledMessage;
        int iWakelockPlusApiCompanioncodec2;
        int iWakelockPlusApiCompanionExternalSyntheticLambda0;
        int iColorUtils2;
        int iIsEnabledMessage2;
        int iWakelockPlusApiCompanioncodec22;
        int iWakelockPlusApiCompanionExternalSyntheticLambda02;
        int i3 = 267386880;
        int i4 = 1048575;
        if (this.ICustomTabsCallbackDefault) {
            Unsafe unsafe = IsEnabledMessage;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int[] iArr = this.ColorUtils;
                if (i5 >= iArr.length) {
                    UnknownFieldSchema<?, ?> unknownFieldSchema = this.ICustomTabsCallback;
                    return i6 + unknownFieldSchema.IsEnabledMessageCompanion(unknownFieldSchema.FlutterError(t));
                }
                int i7 = iArr[i5 + 1];
                int i8 = (i7 & 267386880) >>> 20;
                int i9 = iArr[i5];
                long j = i7 & 1048575;
                int i10 = (i8 < FieldType.DOUBLE_LIST_PACKED.INotificationSideChannelStub || i8 > FieldType.SINT64_LIST_PACKED.INotificationSideChannelStub) ? 0 : this.ColorUtils[i5 + 2] & 1048575;
                switch (i8) {
                    case 0:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 1:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ToggleMessage(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 2:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtilsCompanion(i9, UnsafeUtil.WakelockPlusApiCompanion(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 3:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, UnsafeUtil.WakelockPlusApiCompanion(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 4:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtilsCompanion(i9, UnsafeUtil.Messages_gKt(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 5:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 6:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 7:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.FlutterError(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 8:
                        if (ColorUtils((Object) t, i5)) {
                            Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(t, j);
                            if (objWakelockPlusApi instanceof ByteString) {
                                iColorUtils2 = CodedOutputStream.ColorUtils(i9, (ByteString) objWakelockPlusApi);
                            } else {
                                iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, (String) objWakelockPlusApi);
                            }
                            i6 += iColorUtils2;
                        }
                        break;
                    case 9:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = SchemaUtil.IsEnabledMessage(i9, UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 10:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9, (ByteString) UnsafeUtil.WakelockPlusApi(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 11:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9, UnsafeUtil.Messages_gKt(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 12:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, UnsafeUtil.Messages_gKt(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 13:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.WakelockPlusApiCodec(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 14:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda1(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 15:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, UnsafeUtil.Messages_gKt(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 16:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, UnsafeUtil.WakelockPlusApiCompanion(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 17:
                        if (ColorUtils((Object) t, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, (MessageLite) UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 18:
                        iColorUtils2 = SchemaUtil.FlutterError(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 19:
                        iColorUtils2 = SchemaUtil.IsEnabledMessageCompanion(i9, (List<?>) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 20:
                        iColorUtils2 = SchemaUtil.ToggleMessageCompanion(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 21:
                        iColorUtils2 = SchemaUtil.WakelockPlusApiCompanioncodec2(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 22:
                        iColorUtils2 = SchemaUtil.ToggleMessage(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 23:
                        iColorUtils2 = SchemaUtil.FlutterError(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 24:
                        iColorUtils2 = SchemaUtil.IsEnabledMessageCompanion(i9, (List<?>) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 25:
                        iColorUtils2 = SchemaUtil.IsEnabledMessage(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 26:
                        iColorUtils2 = SchemaUtil.Messages_gKt(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 27:
                        iColorUtils2 = SchemaUtil.ColorUtils(i9, (List<?>) UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                        i6 += iColorUtils2;
                        break;
                    case 28:
                        iColorUtils2 = SchemaUtil.ColorUtils(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 29:
                        iColorUtils2 = SchemaUtil.ArtificialStackFrames(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 30:
                        iColorUtils2 = SchemaUtil.ColorUtilsCompanion(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 31:
                        iColorUtils2 = SchemaUtil.IsEnabledMessageCompanion(i9, (List<?>) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 32:
                        iColorUtils2 = SchemaUtil.FlutterError(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 33:
                        iColorUtils2 = SchemaUtil.WakelockPlusApi(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 34:
                        iColorUtils2 = SchemaUtil.WakelockPlusApiCompanion(i9, (List) UnsafeUtil.WakelockPlusApi(t, j));
                        i6 += iColorUtils2;
                        break;
                    case 35:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessage((List<?>) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 36:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessageCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 37:
                        iIsEnabledMessage2 = SchemaUtil.WakelockPlusApi((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 38:
                        iIsEnabledMessage2 = SchemaUtil.WakelockPlusApiCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 39:
                        iIsEnabledMessage2 = SchemaUtil.FlutterError((List<Integer>) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 40:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessage((List<?>) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 41:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessageCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 42:
                        iIsEnabledMessage2 = SchemaUtil.ColorUtilsCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 43:
                        iIsEnabledMessage2 = SchemaUtil.ToggleMessage((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 44:
                        iIsEnabledMessage2 = SchemaUtil.ColorUtils((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 45:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessageCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 46:
                        iIsEnabledMessage2 = SchemaUtil.IsEnabledMessage((List<?>) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 47:
                        iIsEnabledMessage2 = SchemaUtil.Messages_gKt((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 48:
                        iIsEnabledMessage2 = SchemaUtil.ToggleMessageCompanion((List) unsafe.getObject(t, j));
                        if (iIsEnabledMessage2 > 0) {
                            if (this._BOUNDARY) {
                                unsafe.putInt(t, i10, iIsEnabledMessage2);
                            }
                            iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i9);
                            iWakelockPlusApiCompanionExternalSyntheticLambda02 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage2);
                            iColorUtils2 = iWakelockPlusApiCompanioncodec22 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + iIsEnabledMessage2;
                            i6 += iColorUtils2;
                        }
                        break;
                    case 49:
                        iColorUtils2 = SchemaUtil.IsEnabledMessage(i9, (List<MessageLite>) UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                        i6 += iColorUtils2;
                        break;
                    case 50:
                        iColorUtils2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(i9, UnsafeUtil.WakelockPlusApi(t, j), this.ArtificialStackFrames[(i5 / 3) * 2]);
                        i6 += iColorUtils2;
                        break;
                    case 51:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 52:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ToggleMessage(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 53:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtilsCompanion(i9, ((Long) UnsafeUtil.WakelockPlusApi(t, j)).longValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 54:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, ((Long) UnsafeUtil.WakelockPlusApi(t, j)).longValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 55:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtilsCompanion(i9, ((Integer) UnsafeUtil.WakelockPlusApi(t, j)).intValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 56:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 57:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 58:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.FlutterError(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 59:
                        if (IsEnabledMessage(t, i9, i5)) {
                            Object objWakelockPlusApi2 = UnsafeUtil.WakelockPlusApi(t, j);
                            if (objWakelockPlusApi2 instanceof ByteString) {
                                iColorUtils2 = CodedOutputStream.ColorUtils(i9, (ByteString) objWakelockPlusApi2);
                            } else {
                                iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, (String) objWakelockPlusApi2);
                            }
                            i6 += iColorUtils2;
                        }
                        break;
                    case 60:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = SchemaUtil.IsEnabledMessage(i9, UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 61:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9, (ByteString) UnsafeUtil.WakelockPlusApi(t, j));
                            i6 += iColorUtils2;
                        }
                        break;
                    case 62:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.ColorUtils(i9, ((Integer) UnsafeUtil.WakelockPlusApi(t, j)).intValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 63:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, ((Integer) UnsafeUtil.WakelockPlusApi(t, j)).intValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 64:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.WakelockPlusApiCodec(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 65:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda1(i9);
                            i6 += iColorUtils2;
                        }
                        break;
                    case 66:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, ((Integer) UnsafeUtil.WakelockPlusApi(t, j)).intValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 67:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessage(i9, ((Long) UnsafeUtil.WakelockPlusApi(t, j)).longValue());
                            i6 += iColorUtils2;
                        }
                        break;
                    case 68:
                        if (IsEnabledMessage(t, i9, i5)) {
                            iColorUtils2 = CodedOutputStream.IsEnabledMessageCompanion(i9, (MessageLite) UnsafeUtil.WakelockPlusApi(t, j), FlutterError(i5));
                            i6 += iColorUtils2;
                        }
                        break;
                }
                i5 += 3;
            }
        } else {
            Unsafe unsafe2 = IsEnabledMessage;
            int i11 = -1;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.ColorUtils;
                if (i12 >= iArr2.length) {
                    int iIsEnabledMessage3 = i13 + IsEnabledMessage(this.ICustomTabsCallback, t);
                    if (this.Messages_gKt) {
                        FieldSet<T> fieldSetIsEnabledMessage = this.ToggleMessageCompanion.IsEnabledMessage(t);
                        int iFlutterError = 0;
                        for (int i15 = 0; i15 < fieldSetIsEnabledMessage.ColorUtilsCompanion.FlutterError(); i15++) {
                            Map.Entry entryColorUtils = fieldSetIsEnabledMessage.ColorUtilsCompanion.ColorUtils(i15);
                            iFlutterError += FieldSet.FlutterError((FieldSet.FieldDescriptorLite<?>) entryColorUtils.getKey(), entryColorUtils.getValue());
                        }
                        for (Map.Entry entry : fieldSetIsEnabledMessage.ColorUtilsCompanion.ColorUtils()) {
                            iFlutterError += FieldSet.FlutterError((FieldSet.FieldDescriptorLite<?>) entry.getKey(), entry.getValue());
                        }
                        iIsEnabledMessage3 += iFlutterError;
                    }
                    return iIsEnabledMessage3;
                }
                int i16 = iArr2[i12 + 1];
                int i17 = iArr2[i12];
                int i18 = (i16 & i3) >>> 20;
                if (i18 <= 17) {
                    i = iArr2[i12 + 2];
                    int i19 = i & i4;
                    if (i19 != i11) {
                        i14 = unsafe2.getInt(t, i19);
                        i11 = i19;
                    }
                    i2 = 1 << (i >>> 20);
                } else {
                    i = (!this._BOUNDARY || i18 < FieldType.DOUBLE_LIST_PACKED.INotificationSideChannelStub || i18 > FieldType.SINT64_LIST_PACKED.INotificationSideChannelStub) ? 0 : this.ColorUtils[i12 + 2] & i4;
                    i2 = 0;
                }
                long j2 = i16 & i4;
                switch (i18) {
                    case 0:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 1:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.ToggleMessage(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 2:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.ColorUtilsCompanion(i17, unsafe2.getLong(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 3:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, unsafe2.getLong(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 4:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.ColorUtilsCompanion(i17, unsafe2.getInt(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 5:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 6:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 7:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.FlutterError(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 8:
                        if ((i2 & i14) != 0) {
                            Object object = unsafe2.getObject(t, j2);
                            if (object instanceof ByteString) {
                                iColorUtils = CodedOutputStream.ColorUtils(i17, (ByteString) object);
                            } else {
                                iColorUtils = CodedOutputStream.IsEnabledMessage(i17, (String) object);
                            }
                            i13 += iColorUtils;
                        }
                        break;
                    case 9:
                        if ((i2 & i14) != 0) {
                            iColorUtils = SchemaUtil.IsEnabledMessage(i17, unsafe2.getObject(t, j2), FlutterError(i12));
                            i13 += iColorUtils;
                        }
                        break;
                    case 10:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17, (ByteString) unsafe2.getObject(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 11:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17, unsafe2.getInt(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 12:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, unsafe2.getInt(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 13:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.WakelockPlusApiCodec(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 14:
                        if ((i14 & i2) != 0) {
                            iColorUtils = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda1(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 15:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17, unsafe2.getInt(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 16:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17, unsafe2.getLong(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 17:
                        if ((i2 & i14) != 0) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, (MessageLite) unsafe2.getObject(t, j2), FlutterError(i12));
                            i13 += iColorUtils;
                        }
                        break;
                    case 18:
                        iColorUtils = SchemaUtil.FlutterError(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 19:
                        iColorUtils = SchemaUtil.IsEnabledMessageCompanion(i17, (List<?>) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 20:
                        iColorUtils = SchemaUtil.ToggleMessageCompanion(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 21:
                        iColorUtils = SchemaUtil.WakelockPlusApiCompanioncodec2(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 22:
                        iColorUtils = SchemaUtil.ToggleMessage(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 23:
                        iColorUtils = SchemaUtil.FlutterError(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 24:
                        iColorUtils = SchemaUtil.IsEnabledMessageCompanion(i17, (List<?>) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 25:
                        iColorUtils = SchemaUtil.IsEnabledMessage(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 26:
                        iColorUtils = SchemaUtil.Messages_gKt(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 27:
                        iColorUtils = SchemaUtil.ColorUtils(i17, (List<?>) unsafe2.getObject(t, j2), FlutterError(i12));
                        i13 += iColorUtils;
                        break;
                    case 28:
                        iColorUtils = SchemaUtil.ColorUtils(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 29:
                        iColorUtils = SchemaUtil.ArtificialStackFrames(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 30:
                        iColorUtils = SchemaUtil.ColorUtilsCompanion(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 31:
                        iColorUtils = SchemaUtil.IsEnabledMessageCompanion(i17, (List<?>) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 32:
                        iColorUtils = SchemaUtil.FlutterError(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 33:
                        iColorUtils = SchemaUtil.WakelockPlusApi(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 34:
                        iColorUtils = SchemaUtil.WakelockPlusApiCompanion(i17, (List) unsafe2.getObject(t, j2));
                        i13 += iColorUtils;
                        break;
                    case 35:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessage((List<?>) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 36:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessageCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 37:
                        iIsEnabledMessage = SchemaUtil.WakelockPlusApi((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 38:
                        iIsEnabledMessage = SchemaUtil.WakelockPlusApiCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 39:
                        iIsEnabledMessage = SchemaUtil.FlutterError((List<Integer>) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 40:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessage((List<?>) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 41:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessageCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 42:
                        iIsEnabledMessage = SchemaUtil.ColorUtilsCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 43:
                        iIsEnabledMessage = SchemaUtil.ToggleMessage((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 44:
                        iIsEnabledMessage = SchemaUtil.ColorUtils((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 45:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessageCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 46:
                        iIsEnabledMessage = SchemaUtil.IsEnabledMessage((List<?>) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 47:
                        iIsEnabledMessage = SchemaUtil.Messages_gKt((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 48:
                        iIsEnabledMessage = SchemaUtil.ToggleMessageCompanion((List) unsafe2.getObject(t, j2));
                        if (iIsEnabledMessage > 0) {
                            if (this._BOUNDARY) {
                                unsafe2.putInt(t, i, iIsEnabledMessage);
                            }
                            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i17);
                            iWakelockPlusApiCompanionExternalSyntheticLambda0 = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(iIsEnabledMessage);
                            iColorUtils = iIsEnabledMessage + iWakelockPlusApiCompanioncodec2 + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                            i13 += iColorUtils;
                        }
                        break;
                    case 49:
                        iColorUtils = SchemaUtil.IsEnabledMessage(i17, (List<MessageLite>) unsafe2.getObject(t, j2), FlutterError(i12));
                        i13 += iColorUtils;
                        break;
                    case 50:
                        iColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(i17, unsafe2.getObject(t, j2), this.ArtificialStackFrames[(i12 / 3) * 2]);
                        i13 += iColorUtils;
                        break;
                    case 51:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 52:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ToggleMessage(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 53:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ColorUtilsCompanion(i17, ((Long) UnsafeUtil.WakelockPlusApi(t, j2)).longValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 54:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, ((Long) UnsafeUtil.WakelockPlusApi(t, j2)).longValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 55:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ColorUtilsCompanion(i17, ((Integer) UnsafeUtil.WakelockPlusApi(t, j2)).intValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 56:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 57:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 58:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.FlutterError(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 59:
                        if (IsEnabledMessage(t, i17, i12)) {
                            Object object2 = unsafe2.getObject(t, j2);
                            if (object2 instanceof ByteString) {
                                iColorUtils = CodedOutputStream.ColorUtils(i17, (ByteString) object2);
                            } else {
                                iColorUtils = CodedOutputStream.IsEnabledMessage(i17, (String) object2);
                            }
                            i13 += iColorUtils;
                        }
                        break;
                    case 60:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = SchemaUtil.IsEnabledMessage(i17, unsafe2.getObject(t, j2), FlutterError(i12));
                            i13 += iColorUtils;
                        }
                        break;
                    case 61:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17, (ByteString) unsafe2.getObject(t, j2));
                            i13 += iColorUtils;
                        }
                        break;
                    case 62:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.ColorUtils(i17, ((Integer) UnsafeUtil.WakelockPlusApi(t, j2)).intValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 63:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, ((Integer) UnsafeUtil.WakelockPlusApi(t, j2)).intValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 64:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.WakelockPlusApiCodec(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 65:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda1(i17);
                            i13 += iColorUtils;
                        }
                        break;
                    case 66:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17, ((Integer) UnsafeUtil.WakelockPlusApi(t, j2)).intValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 67:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessage(i17, ((Long) UnsafeUtil.WakelockPlusApi(t, j2)).longValue());
                            i13 += iColorUtils;
                        }
                        break;
                    case 68:
                        if (IsEnabledMessage(t, i17, i12)) {
                            iColorUtils = CodedOutputStream.IsEnabledMessageCompanion(i17, (MessageLite) unsafe2.getObject(t, j2), FlutterError(i12));
                            i13 += iColorUtils;
                        }
                        break;
                }
                i12 += 3;
                i3 = 267386880;
                i4 = 1048575;
            }
        }
    }

    private static <UT, UB> int IsEnabledMessage(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t) {
        return unknownFieldSchema.IsEnabledMessageCompanion(unknownFieldSchema.FlutterError(t));
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(T r13, androidx.content.preferences.protobuf.Writer r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.IsEnabledMessage(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(T r18, androidx.content.preferences.protobuf.Writer r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.FlutterError(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    private <K, V> void IsEnabledMessage(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.IsEnabledMessageCompanion(i, this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(this.ArtificialStackFrames[(i2 / 3) * 2]), this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(obj));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06c6 A[Catch: all -> 0x06c2, TRY_ENTER, TryCatch #1 {all -> 0x06c2, blocks: (B:186:0x06a1, B:200:0x06c6, B:201:0x06cb), top: B:225:0x06a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06f0 A[LOOP:2: B:213:0x06ec->B:215:0x06f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06d1 A[SYNTHETIC] */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(T r18, androidx.content.preferences.protobuf.Reader r19, androidx.content.preferences.protobuf.ExtensionRegistryLite r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.ColorUtilsCompanion(java.lang.Object, androidx.datastore.preferences.protobuf.Reader, androidx.datastore.preferences.protobuf.ExtensionRegistryLite):void");
    }

    static UnknownFieldSetLite ColorUtils(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.IsEnabledMessageCompanion()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteFlutterError = UnknownFieldSetLite.FlutterError();
        generatedMessageLite.unknownFields = unknownFieldSetLiteFlutterError;
        return unknownFieldSetLiteFlutterError;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MessageSchema$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            ColorUtils = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtils[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtils[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtils[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtils[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtils[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtils[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                ColorUtils[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                ColorUtils[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                ColorUtils[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static int ColorUtilsCompanion(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) throws IOException {
        switch (AnonymousClass1.ColorUtils[fieldType.ordinal()]) {
            case 1:
                int iIsEnabledMessage = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                registers.ColorUtilsCompanion = Boolean.valueOf(registers.IsEnabledMessage != 0);
                return iIsEnabledMessage;
            case 2:
                return ArrayDecoders.ColorUtils(bArr, i, registers);
            case 3:
                registers.ColorUtilsCompanion = Double.valueOf(ArrayDecoders.IsEnabledMessage(bArr, i));
                return i + 8;
            case 4:
            case 5:
                registers.ColorUtilsCompanion = Integer.valueOf(ArrayDecoders.FlutterError(bArr, i));
                return i + 4;
            case 6:
            case 7:
                registers.ColorUtilsCompanion = Long.valueOf(ArrayDecoders.ColorUtils(bArr, i));
                return i + 8;
            case 8:
                registers.ColorUtilsCompanion = Float.valueOf(ArrayDecoders.ColorUtilsCompanion(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iColorUtilsCompanion = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                registers.ColorUtilsCompanion = Integer.valueOf(registers.IsEnabledMessageCompanion);
                return iColorUtilsCompanion;
            case 12:
            case 13:
                int iIsEnabledMessage2 = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                registers.ColorUtilsCompanion = Long.valueOf(registers.IsEnabledMessage);
                return iIsEnabledMessage2;
            case 14:
                return ArrayDecoders.ColorUtilsCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(cls), bArr, i, i2, registers);
            case 15:
                int iColorUtilsCompanion2 = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                registers.ColorUtilsCompanion = Integer.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion));
                return iColorUtilsCompanion2;
            case 16:
                int iIsEnabledMessage3 = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                registers.ColorUtilsCompanion = Long.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessage));
                return iIsEnabledMessage3;
            case 17:
                return ArrayDecoders.IsEnabledMessageCompanion(bArr, i, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int IsEnabledMessageCompanion(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, ArrayDecoders.Registers registers) throws IOException {
        int iWakelockPlusApiCompanioncodec2;
        Unsafe unsafe = IsEnabledMessage;
        Internal.ProtobufList protobufListIsEnabledMessage = (Internal.ProtobufList) unsafe.getObject(t, j2);
        if (!protobufListIsEnabledMessage.IsEnabledMessageCompanion()) {
            int size = protobufListIsEnabledMessage.size();
            protobufListIsEnabledMessage = protobufListIsEnabledMessage.IsEnabledMessage(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, protobufListIsEnabledMessage);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return ArrayDecoders.ColorUtilsCompanion(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 1 ? ArrayDecoders.ColorUtils(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return ArrayDecoders.ColorUtils(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 5 ? ArrayDecoders.ToggleMessage(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return ArrayDecoders.Messages_gKt(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 0 ? ArrayDecoders.WakelockPlusApiCompanionExternalSyntheticLambda0(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return ArrayDecoders.WakelockPlusApiCompanion(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 0 ? ArrayDecoders.WakelockPlusApiCompanioncodec2(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return ArrayDecoders.FlutterError(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 1 ? ArrayDecoders.IsEnabledMessage(i3, bArr, i, i2, (Internal.ProtobufList<?>) protobufListIsEnabledMessage, registers) : i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return ArrayDecoders.IsEnabledMessage(bArr, i, (Internal.ProtobufList<?>) protobufListIsEnabledMessage, registers);
                }
                return i5 == 5 ? ArrayDecoders.FlutterError(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return ArrayDecoders.IsEnabledMessageCompanion(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 0 ? ArrayDecoders.IsEnabledMessageCompanion(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    return ArrayDecoders.ToggleMessageCompanion(i3, bArr, i, i2, protobufListIsEnabledMessage, registers);
                }
                return ArrayDecoders.WakelockPlusApiCompanion(i3, bArr, i, i2, protobufListIsEnabledMessage, registers);
            case 27:
                return i5 == 2 ? ArrayDecoders.ColorUtils(FlutterError(i6), i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 28:
                return i5 == 2 ? ArrayDecoders.ColorUtilsCompanion(i3, bArr, i, i2, (Internal.ProtobufList<?>) protobufListIsEnabledMessage, registers) : i;
            case 30:
            case 44:
                if (i5 == 2) {
                    iWakelockPlusApiCompanioncodec2 = ArrayDecoders.WakelockPlusApiCompanion(bArr, i, protobufListIsEnabledMessage, registers);
                } else {
                    if (i5 != 0) {
                        return i;
                    }
                    iWakelockPlusApiCompanioncodec2 = ArrayDecoders.WakelockPlusApiCompanioncodec2(i3, bArr, i, i2, protobufListIsEnabledMessage, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.IsEnabledMessageCompanion()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.IsEnabledMessageCompanion(i4, protobufListIsEnabledMessage, (Internal.EnumVerifier) this.ArtificialStackFrames[((i6 / 3) * 2) + 1], unknownFieldSetLite, this.ICustomTabsCallback);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return iWakelockPlusApiCompanioncodec2;
            case 33:
            case 47:
                if (i5 == 2) {
                    return ArrayDecoders.WakelockPlusApi(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 0 ? ArrayDecoders.WakelockPlusApi(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return ArrayDecoders.ToggleMessage(bArr, i, protobufListIsEnabledMessage, registers);
                }
                return i5 == 0 ? ArrayDecoders.Messages_gKt(i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            case 49:
                return i5 == 3 ? ArrayDecoders.IsEnabledMessageCompanion(FlutterError(i6), i3, bArr, i, i2, protobufListIsEnabledMessage, registers) : i;
            default:
                return i;
        }
    }

    private <K, V> int ColorUtilsCompanion(T t, byte[] bArr, int i, int i2, int i3, long j, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = IsEnabledMessage;
        Object obj = this.ArtificialStackFrames[(i3 / 3) * 2];
        Object object = unsafe.getObject(t, j);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(object)) {
            Object objColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(objColorUtilsCompanion, object);
            unsafe.putObject(t, j, objColorUtilsCompanion);
            object = objColorUtilsCompanion;
        }
        MapEntryLite.Metadata<?, ?> metadataFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(obj);
        Map<?, ?> mapColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(object);
        int iColorUtilsCompanion = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
        int i4 = registers.IsEnabledMessageCompanion;
        if (i4 < 0 || i4 > i2 - iColorUtilsCompanion) {
            throw InvalidProtocolBufferException.Messages_gKt();
        }
        int i5 = iColorUtilsCompanion + i4;
        Object obj2 = metadataFlutterError.ColorUtils;
        Object obj3 = metadataFlutterError.IsEnabledMessageCompanion;
        while (iColorUtilsCompanion < i5) {
            int iIsEnabledMessage = iColorUtilsCompanion + 1;
            int i6 = bArr[iColorUtilsCompanion];
            if (i6 < 0) {
                iIsEnabledMessage = ArrayDecoders.IsEnabledMessage(i6, bArr, iIsEnabledMessage, registers);
                i6 = registers.IsEnabledMessageCompanion;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == metadataFlutterError.IsEnabledMessage.ICustomTabsCallback) {
                    iColorUtilsCompanion = ColorUtilsCompanion(bArr, iIsEnabledMessage, i2, metadataFlutterError.IsEnabledMessage, metadataFlutterError.IsEnabledMessageCompanion.getClass(), registers);
                    obj3 = registers.ColorUtilsCompanion;
                } else {
                    iColorUtilsCompanion = ArrayDecoders.IsEnabledMessageCompanion(i6, bArr, iIsEnabledMessage, i2, registers);
                }
            } else if (i8 == metadataFlutterError.FlutterError.ICustomTabsCallback) {
                iColorUtilsCompanion = ColorUtilsCompanion(bArr, iIsEnabledMessage, i2, metadataFlutterError.FlutterError, null, registers);
                obj2 = registers.ColorUtilsCompanion;
            } else {
                iColorUtilsCompanion = ArrayDecoders.IsEnabledMessageCompanion(i6, bArr, iIsEnabledMessage, i2, registers);
            }
        }
        if (iColorUtilsCompanion != i5) {
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        mapColorUtils.put(obj2, obj3);
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int FlutterError(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = IsEnabledMessage;
        long j2 = this.ColorUtils[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(ArrayDecoders.IsEnabledMessage(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(ArrayDecoders.ColorUtilsCompanion(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iIsEnabledMessage = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                unsafe.putObject(t, j, Long.valueOf(registers.IsEnabledMessage));
                unsafe.putInt(t, j2, i4);
                return iIsEnabledMessage;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iColorUtilsCompanion = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                unsafe.putObject(t, j, Integer.valueOf(registers.IsEnabledMessageCompanion));
                unsafe.putInt(t, j2, i4);
                return iColorUtilsCompanion;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(ArrayDecoders.ColorUtils(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(ArrayDecoders.FlutterError(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iIsEnabledMessage2 = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                unsafe.putObject(t, j, Boolean.valueOf(registers.IsEnabledMessage != 0));
                unsafe.putInt(t, j2, i4);
                return iIsEnabledMessage2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iColorUtilsCompanion2 = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                int i13 = registers.IsEnabledMessageCompanion;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !Utf8.IsEnabledMessageCompanion(bArr, iColorUtilsCompanion2, iColorUtilsCompanion2 + i13)) {
                        throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                    }
                    unsafe.putObject(t, j, new String(bArr, iColorUtilsCompanion2, i13, Internal.IsEnabledMessage));
                    iColorUtilsCompanion2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iColorUtilsCompanion2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iColorUtilsCompanion3 = ArrayDecoders.ColorUtilsCompanion(FlutterError(i8), bArr, i, i2, registers);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, registers.ColorUtilsCompanion);
                } else {
                    unsafe.putObject(t, j, Internal.IsEnabledMessage(object, registers.ColorUtilsCompanion));
                }
                unsafe.putInt(t, j2, i4);
                return iColorUtilsCompanion3;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iColorUtils = ArrayDecoders.ColorUtils(bArr, i, registers);
                unsafe.putObject(t, j, registers.ColorUtilsCompanion);
                unsafe.putInt(t, j2, i4);
                return iColorUtils;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iColorUtilsCompanion4 = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                int i14 = registers.IsEnabledMessageCompanion;
                Internal.EnumVerifier enumVerifier = (Internal.EnumVerifier) this.ArtificialStackFrames[((i8 / 3) * 2) + 1];
                if (enumVerifier == null || enumVerifier.ColorUtilsCompanion(i14)) {
                    unsafe.putObject(t, j, Integer.valueOf(i14));
                    unsafe.putInt(t, j2, i4);
                } else {
                    GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
                    UnknownFieldSetLite unknownFieldSetLiteFlutterError = generatedMessageLite.unknownFields;
                    if (unknownFieldSetLiteFlutterError == UnknownFieldSetLite.IsEnabledMessageCompanion()) {
                        unknownFieldSetLiteFlutterError = UnknownFieldSetLite.FlutterError();
                        generatedMessageLite.unknownFields = unknownFieldSetLiteFlutterError;
                    }
                    unknownFieldSetLiteFlutterError.FlutterError(i3, Long.valueOf(i14));
                }
                return iColorUtilsCompanion4;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iColorUtilsCompanion5 = ArrayDecoders.ColorUtilsCompanion(bArr, i, registers);
                unsafe.putObject(t, j, Integer.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion)));
                unsafe.putInt(t, j2, i4);
                return iColorUtilsCompanion5;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iIsEnabledMessage3 = ArrayDecoders.IsEnabledMessage(bArr, i, registers);
                unsafe.putObject(t, j, Long.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessage)));
                unsafe.putInt(t, j2, i4);
                return iIsEnabledMessage3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iColorUtilsCompanion6 = ArrayDecoders.ColorUtilsCompanion(FlutterError(i8), bArr, i, i2, (i3 & (-8)) | 4, registers);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, registers.ColorUtilsCompanion);
                } else {
                    unsafe.putObject(t, j, Internal.IsEnabledMessage(object2, registers.ColorUtilsCompanion));
                }
                unsafe.putInt(t, j2, i4);
                return iColorUtilsCompanion6;
            default:
                return i;
        }
    }

    private Schema FlutterError(int i) {
        int i2 = (i / 3) * 2;
        Schema schema = (Schema) this.ArtificialStackFrames[i2];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaIsEnabledMessageCompanion = Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion((Class) this.ArtificialStackFrames[i2 + 1]);
        this.ArtificialStackFrames[i2] = schemaIsEnabledMessageCompanion;
        return schemaIsEnabledMessageCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x03ab, code lost:
    
        if (r0 != r6) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03d3, code lost:
    
        if (r0 != r15) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03f4, code lost:
    
        if (r0 != r15) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03f6, code lost:
    
        r11 = r27;
        r6 = r28;
        r10 = r30;
        r9 = r32;
        r12 = r33;
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0406, code lost:
    
        r10 = r30;
        r9 = r32;
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x009a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:152:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int FlutterError(T r28, byte[] r29, int r30, int r31, int r32, androidx.datastore.preferences.protobuf.ArrayDecoders.Registers r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.FlutterError(java.lang.Object, byte[], int, int, int, androidx.datastore.preferences.protobuf.ArrayDecoders$Registers):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0205, code lost:
    
        if (r0 != r15) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0235, code lost:
    
        if (r0 != r15) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0254, code lost:
    
        if (r0 == r15) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0256, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x027a, code lost:
    
        r2 = r17;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0072. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(T r28, byte[] r29, int r30, int r31, androidx.datastore.preferences.protobuf.ArrayDecoders.Registers r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.ColorUtils(java.lang.Object, byte[], int, int, androidx.datastore.preferences.protobuf.ArrayDecoders$Registers):void");
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void IsEnabledMessageCompanion(T t) {
        int i;
        int i2 = this.WakelockPlusApiCompanion;
        while (true) {
            i = this._CREATION;
            if (i2 >= i) {
                break;
            }
            long j = this.ColorUtils[this.ToggleMessage[i2] + 1] & 1048575;
            Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(t, j);
            if (objWakelockPlusApi != null) {
                UnsafeUtil.ColorUtilsCompanion(t, j, this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(objWakelockPlusApi));
            }
            i2++;
        }
        int length = this.ToggleMessage.length;
        while (i < length) {
            this.WakelockPlusApi.ColorUtils(t, this.ToggleMessage[i]);
            i++;
        }
        this.ICustomTabsCallback.ColorUtils(t);
        if (this.Messages_gKt) {
            this.ToggleMessageCompanion.ColorUtils(t);
        }
    }

    private final <UT, UB> UB ColorUtils(Object obj, int i, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Internal.EnumVerifier enumVerifier;
        int i2 = this.ColorUtils[i];
        Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(obj, r0[i + 1] & 1048575);
        return (objWakelockPlusApi == null || (enumVerifier = (Internal.EnumVerifier) this.ArtificialStackFrames[((i / 3) * 2) + 1]) == null) ? ub : (UB) IsEnabledMessageCompanion(i, i2, this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(objWakelockPlusApi), enumVerifier, ub, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB IsEnabledMessageCompanion(int i, int i2, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> metadataFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(this.ArtificialStackFrames[(i / 3) * 2]);
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.ColorUtilsCompanion(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.IsEnabledMessageCompanion();
                }
                ByteString.CodedBuilder codedBuilderIsEnabledMessageCompanion = ByteString.IsEnabledMessageCompanion(MapEntryLite.ColorUtilsCompanion(metadataFlutterError, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.ColorUtils(codedBuilderIsEnabledMessageCompanion.ColorUtilsCompanion, metadataFlutterError, next.getKey(), next.getValue());
                    if (codedBuilderIsEnabledMessageCompanion.ColorUtilsCompanion.ToggleMessageCompanion() == 0) {
                        unknownFieldSchema.ColorUtilsCompanion(ub, i2, new ByteString.LiteralByteString(codedBuilderIsEnabledMessageCompanion.FlutterError));
                        it.remove();
                    } else {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.preferences.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.datastore.preferences.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.datastore.preferences.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [androidx.datastore.preferences.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage(T r14) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSchema.IsEnabledMessage(java.lang.Object):boolean");
    }

    private static void ColorUtils(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.ColorUtils(i, (String) obj);
        } else {
            writer.FlutterError(i, (ByteString) obj);
        }
    }

    private void ColorUtils(Object obj, int i, Reader reader) throws IOException {
        if ((536870912 & i) != 0) {
            UnsafeUtil.ColorUtilsCompanion(obj, i & 1048575, reader._BOUNDARY());
        } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            UnsafeUtil.ColorUtilsCompanion(obj, i & 1048575, reader._CREATION());
        } else {
            UnsafeUtil.ColorUtilsCompanion(obj, i & 1048575, reader.ColorUtilsCompanion());
        }
    }

    private int IsEnabledMessageCompanion(int i) {
        return this.ColorUtils[i];
    }

    private static <T> double ColorUtils(T t, long j) {
        return UnsafeUtil.ToggleMessageCompanion(t, j);
    }

    private static <T> float ColorUtilsCompanion(T t, long j) {
        return UnsafeUtil.ToggleMessage(t, j);
    }

    private static <T> int IsEnabledMessageCompanion(T t, long j) {
        return UnsafeUtil.Messages_gKt(t, j);
    }

    private static <T> long IsEnabledMessage(T t, long j) {
        return UnsafeUtil.WakelockPlusApiCompanion(t, j);
    }

    private static <T> boolean FlutterError(T t, long j) {
        return UnsafeUtil.FlutterError(t, j);
    }

    private static <T> int ToggleMessageCompanion(T t, long j) {
        return ((Integer) UnsafeUtil.WakelockPlusApi(t, j)).intValue();
    }

    private static <T> long WakelockPlusApiCompanion(T t, long j) {
        return ((Long) UnsafeUtil.WakelockPlusApi(t, j)).longValue();
    }

    private boolean IsEnabledMessage(T t, int i, int i2, int i3) {
        if (this.ICustomTabsCallbackDefault) {
            return ColorUtils((Object) t, i);
        }
        return (i2 & i3) != 0;
    }

    private boolean ColorUtils(T t, int i) {
        boolean zEquals;
        if (this.ICustomTabsCallbackDefault) {
            int i2 = this.ColorUtils[i + 1];
            long j = i2 & 1048575;
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    return UnsafeUtil.ToggleMessageCompanion(t, j) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                case 1:
                    return UnsafeUtil.ToggleMessage(t, j) != 0.0f;
                case 2:
                    return UnsafeUtil.WakelockPlusApiCompanion(t, j) != 0;
                case 3:
                    return UnsafeUtil.WakelockPlusApiCompanion(t, j) != 0;
                case 4:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 5:
                    return UnsafeUtil.WakelockPlusApiCompanion(t, j) != 0;
                case 6:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 7:
                    return UnsafeUtil.FlutterError(t, j);
                case 8:
                    Object objWakelockPlusApi = UnsafeUtil.WakelockPlusApi(t, j);
                    if (objWakelockPlusApi instanceof String) {
                        zEquals = ((String) objWakelockPlusApi).isEmpty();
                    } else if (objWakelockPlusApi instanceof ByteString) {
                        zEquals = ByteString.ColorUtils.equals(objWakelockPlusApi);
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
                case 9:
                    return UnsafeUtil.WakelockPlusApi(t, j) != null;
                case 10:
                    zEquals = ByteString.ColorUtils.equals(UnsafeUtil.WakelockPlusApi(t, j));
                    break;
                case 11:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 12:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 13:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 14:
                    return UnsafeUtil.WakelockPlusApiCompanion(t, j) != 0;
                case 15:
                    return UnsafeUtil.Messages_gKt(t, j) != 0;
                case 16:
                    return UnsafeUtil.WakelockPlusApiCompanion(t, j) != 0;
                case 17:
                    return UnsafeUtil.WakelockPlusApi(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
            return !zEquals;
        }
        int i3 = this.ColorUtils[i + 2];
        return (UnsafeUtil.Messages_gKt(t, (long) (i3 & 1048575)) & (1 << (i3 >>> 20))) != 0;
    }

    private void ColorUtilsCompanion(T t, int i) {
        if (this.ICustomTabsCallbackDefault) {
            return;
        }
        int i2 = this.ColorUtils[i + 2];
        long j = 1048575 & i2;
        UnsafeUtil.ColorUtils((Object) t, j, (1 << (i2 >>> 20)) | UnsafeUtil.Messages_gKt(t, j));
    }

    private boolean IsEnabledMessage(T t, int i, int i2) {
        return UnsafeUtil.Messages_gKt(t, (long) (this.ColorUtils[i2 + 2] & 1048575)) == i;
    }

    private int IsEnabledMessage(int i, int i2) {
        int length = (this.ColorUtils.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.ColorUtils[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
