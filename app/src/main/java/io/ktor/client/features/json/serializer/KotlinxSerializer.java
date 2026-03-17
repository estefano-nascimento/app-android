package io.ktor.client.features.json.serializer;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import io.ktor.client.call.TypeInfo;
import io.ktor.client.features.json.JsonSerializer;
import io.ktor.http.ContentType;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016"}, d2 = {"Lio/ktor/client/features/json/serializer/KotlinxSerializer;", "Lio/ktor/client/features/json/JsonSerializer;", "Lkotlinx/serialization/json/Json;", PendingItemContent.TYPE_JSON, "<init>", "(Lkotlinx/serialization/json/Json;)V", "Lio/ktor/client/call/TypeInfo;", "type", "Lio/ktor/utils/io/core/Input;", "body", "", "read", "(Lio/ktor/client/call/TypeInfo;Lio/ktor/utils/io/core/Input;)Ljava/lang/Object;", "data", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/http/content/OutgoingContent;", "write", "(Ljava/lang/Object;Lio/ktor/http/ContentType;)Lio/ktor/http/content/OutgoingContent;", "", "writeContent$ktor_client_serialization", "(Ljava/lang/Object;)Ljava/lang/String;", "Lkotlinx/serialization/json/Json;", "Companion"}, k = 1, mv = {1, 4, 1})
public final class KotlinxSerializer implements JsonSerializer {
    private final Json json;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json DefaultJsonConfiguration = JsonKt.IsEnabledMessageCompanion(new Function1<JsonBuilder, Unit>() { // from class: io.ktor.client.features.json.serializer.KotlinxSerializer$Companion$DefaultJsonConfiguration$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "");
            jsonBuilder.ToggleMessageCompanion = false;
            jsonBuilder.Messages_gKt = false;
            jsonBuilder.IsEnabledMessage = true;
            jsonBuilder.WakelockPlusApiCompanioncodec2 = false;
        }
    });
    private static final Json DefaultJson = JsonKt.IsEnabledMessageCompanion(new Function1<JsonBuilder, Unit>() { // from class: io.ktor.client.features.json.serializer.KotlinxSerializer$Companion$DefaultJson$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "");
            jsonBuilder.ToggleMessageCompanion = false;
            jsonBuilder.Messages_gKt = false;
            jsonBuilder.IsEnabledMessage = true;
            jsonBuilder.WakelockPlusApiCompanioncodec2 = false;
        }
    });

    public KotlinxSerializer(Json json) {
        Intrinsics.checkNotNullParameter(json, "");
        this.json = json;
    }

    @Override // io.ktor.client.features.json.JsonSerializer
    public final OutgoingContent write(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "");
        return JsonSerializer.DefaultImpls.write(this, obj);
    }

    public /* synthetic */ KotlinxSerializer(Json json, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DefaultJson : json);
    }

    @Override // io.ktor.client.features.json.JsonSerializer
    public final OutgoingContent write(Object data, ContentType contentType) {
        Intrinsics.checkNotNullParameter(data, "");
        Intrinsics.checkNotNullParameter(contentType, "");
        return new TextContent(writeContent$ktor_client_serialization(data), contentType, null, 4, null);
    }

    @Override // io.ktor.client.features.json.JsonSerializer
    public final Object read(TypeInfo type, Input body) {
        KType kotlinType;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(body, "");
        String text$default = StringsKt.readText$default(body, (Charset) null, 0, 3, (Object) null);
        SerializersModule serializersModule = this.json.FlutterError;
        KClass<?> type2 = type.getType();
        Intrinsics.checkNotNullParameter(type2, "");
        KSerializer<Object> kSerializerFlutterError = serializersModule.FlutterError(type2, CollectionsKt.emptyList());
        if (kSerializerFlutterError == null && ((kotlinType = type.getKotlinType()) == null || (kSerializerFlutterError = SerializersKt.IsEnabledMessageCompanion(kotlinType)) == null)) {
            kSerializerFlutterError = SerializersKt.ColorUtils(type.getType());
        }
        Object objIsEnabledMessageCompanion = this.json.IsEnabledMessageCompanion(kSerializerFlutterError, text$default);
        Intrinsics.checkNotNull(objIsEnabledMessageCompanion);
        return objIsEnabledMessageCompanion;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\n\u0010\b"}, d2 = {"Lio/ktor/client/features/json/serializer/KotlinxSerializer$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/json/Json;", "DefaultJson", "Lkotlinx/serialization/json/Json;", "getDefaultJson", "()Lkotlinx/serialization/json/Json;", "DefaultJsonConfiguration", "getDefaultJsonConfiguration", "getDefaultJsonConfiguration$annotations"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        @Deprecated(level = DeprecationLevel.ERROR, message = "DefaultJsonConfiguration is deprecated. Consider using DefaultJson instead.", replaceWith = @ReplaceWith(expression = "DefaultJson", imports = {}))
        public static /* synthetic */ void getDefaultJsonConfiguration$annotations() {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Json getDefaultJsonConfiguration() {
            return KotlinxSerializer.DefaultJsonConfiguration;
        }

        public final Json getDefaultJson() {
            return KotlinxSerializer.DefaultJson;
        }
    }

    public final String writeContent$ktor_client_serialization(Object data) {
        Intrinsics.checkNotNullParameter(data, "");
        Json json = this.json;
        return json.FlutterError(KotlinxSerializerKt.buildSerializer(data, json.FlutterError), data);
    }

    public KotlinxSerializer() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
