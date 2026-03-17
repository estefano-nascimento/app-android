package kotlinx.serialization.json.internal;

import com.google.maps.android.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeReader;", "", "Lkotlinx/serialization/json/JsonConfiguration;", "p0", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "p1", "<init>", "(Lkotlinx/serialization/json/JsonConfiguration;Lkotlinx/serialization/json/internal/AbstractJsonLexer;)V", "Lkotlinx/serialization/json/JsonElement;", "IsEnabledMessageCompanion", "()Lkotlinx/serialization/json/JsonElement;", "IsEnabledMessage", "ColorUtils", "", "Lkotlinx/serialization/json/JsonPrimitive;", "ColorUtilsCompanion", "(Z)Lkotlinx/serialization/json/JsonPrimitive;", "Z", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "I", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonTreeReader {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AbstractJsonLexer ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    public JsonTreeReader(JsonConfiguration jsonConfiguration, AbstractJsonLexer abstractJsonLexer) {
        Intrinsics.checkNotNullParameter(jsonConfiguration, "");
        Intrinsics.checkNotNullParameter(abstractJsonLexer, "");
        this.ColorUtilsCompanion = abstractJsonLexer;
        this.IsEnabledMessageCompanion = jsonConfiguration.Messages_gKt;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a2 -> B:30:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object FlutterError(kotlinx.serialization.json.internal.JsonTreeReader r13, kotlin.DeepRecursiveScope r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.FlutterError(kotlinx.serialization.json.internal.JsonTreeReader, kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonElement IsEnabledMessage() {
        byte bIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        if (this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2() == 4) {
            AbstractJsonLexer.FlutterError(this.ColorUtilsCompanion, "Unexpected leading comma", 0, null, 6);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
            arrayList.add(IsEnabledMessageCompanion());
            bIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
            if (bIsEnabledMessage != 4) {
                AbstractJsonLexer abstractJsonLexer = this.ColorUtilsCompanion;
                boolean z = bIsEnabledMessage == 9;
                int i = abstractJsonLexer.IsEnabledMessageCompanion;
                if (!z) {
                    AbstractJsonLexer.FlutterError(abstractJsonLexer, "Expected end of the array or comma", i, null, 4);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bIsEnabledMessage == 8) {
            this.ColorUtilsCompanion.FlutterError((byte) 9);
        } else if (bIsEnabledMessage == 4) {
            AbstractJsonLexer.FlutterError(this.ColorUtilsCompanion, "Unexpected trailing comma", 0, null, 6);
            throw new KotlinNothingValueException();
        }
        return new JsonArray(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonPrimitive ColorUtilsCompanion(boolean p0) {
        String strMessages_gKt;
        if (this.IsEnabledMessageCompanion || !p0) {
            strMessages_gKt = this.ColorUtilsCompanion.Messages_gKt();
        } else {
            AbstractJsonLexer abstractJsonLexer = this.ColorUtilsCompanion;
            if (abstractJsonLexer.ColorUtilsCompanion != null) {
                strMessages_gKt = abstractJsonLexer.ColorUtilsCompanion;
                Intrinsics.checkNotNull(strMessages_gKt);
                abstractJsonLexer.ColorUtilsCompanion = null;
            } else {
                strMessages_gKt = abstractJsonLexer.ColorUtilsCompanion();
            }
        }
        return (p0 || !Intrinsics.areEqual(strMessages_gKt, BuildConfig.TRAVIS)) ? new JsonLiteral(strMessages_gKt, p0) : JsonNull.INSTANCE;
    }

    public final JsonElement IsEnabledMessageCompanion() {
        JsonElement jsonElementColorUtils;
        byte bWakelockPlusApiCompanioncodec2 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2();
        if (bWakelockPlusApiCompanioncodec2 == 1) {
            return ColorUtilsCompanion(true);
        }
        if (bWakelockPlusApiCompanioncodec2 == 0) {
            return ColorUtilsCompanion(false);
        }
        if (bWakelockPlusApiCompanioncodec2 == 6) {
            int i = this.FlutterError + 1;
            this.FlutterError = i;
            if (i != 200) {
                jsonElementColorUtils = ColorUtils();
            } else {
                jsonElementColorUtils = (JsonElement) DeepRecursiveKt.invoke(new DeepRecursiveFunction(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.INSTANCE);
            }
            this.FlutterError--;
            return jsonElementColorUtils;
        }
        if (bWakelockPlusApiCompanioncodec2 == 8) {
            return IsEnabledMessage();
        }
        AbstractJsonLexer abstractJsonLexer = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Cannot begin reading element, unexpected token: ");
        sb.append((int) bWakelockPlusApiCompanioncodec2);
        AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
        throw new KotlinNothingValueException();
    }

    private final JsonElement ColorUtils() {
        String strColorUtilsCompanion;
        byte bFlutterError = this.ColorUtilsCompanion.FlutterError((byte) 6);
        if (this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2() == 4) {
            AbstractJsonLexer.FlutterError(this.ColorUtilsCompanion, "Unexpected leading comma", 0, null, 6);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                break;
            }
            if (this.IsEnabledMessageCompanion) {
                strColorUtilsCompanion = this.ColorUtilsCompanion.Messages_gKt();
            } else {
                AbstractJsonLexer abstractJsonLexer = this.ColorUtilsCompanion;
                if (abstractJsonLexer.ColorUtilsCompanion != null) {
                    String str = abstractJsonLexer.ColorUtilsCompanion;
                    Intrinsics.checkNotNull(str);
                    abstractJsonLexer.ColorUtilsCompanion = null;
                    strColorUtilsCompanion = str;
                } else {
                    strColorUtilsCompanion = abstractJsonLexer.ColorUtilsCompanion();
                }
            }
            this.ColorUtilsCompanion.FlutterError((byte) 5);
            linkedHashMap.put(strColorUtilsCompanion, IsEnabledMessageCompanion());
            bFlutterError = this.ColorUtilsCompanion.IsEnabledMessage();
            if (bFlutterError != 4) {
                if (bFlutterError != 7) {
                    AbstractJsonLexer.FlutterError(this.ColorUtilsCompanion, "Expected end of the object or comma", 0, null, 6);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bFlutterError == 6) {
            this.ColorUtilsCompanion.FlutterError((byte) 7);
        } else if (bFlutterError == 4) {
            AbstractJsonLexer.FlutterError(this.ColorUtilsCompanion, "Unexpected trailing comma", 0, null, 6);
            throw new KotlinNothingValueException();
        }
        return new JsonObject(linkedHashMap);
    }
}
