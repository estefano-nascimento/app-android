package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\r\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;", "", "Lorg/json/JSONObject;", "p0", "<init>", "(Lorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lorg/json/JSONObject;", "FlutterError", "Companion", "Builder"}, k = 1, mv = {2, 2, 0})
public final class IFramePlayerOptions {
    private static final IFramePlayerOptions ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final JSONObject FlutterError;

    private IFramePlayerOptions(JSONObject jSONObject) {
        this.FlutterError = jSONObject;
    }

    public /* synthetic */ IFramePlayerOptions(JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject);
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions$Companion;", "", "<init>", "()V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;", "ColorUtils", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;", "IsEnabledMessageCompanion", "()Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;"}, k = 1, mv = {2, 2, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static IFramePlayerOptions IsEnabledMessageCompanion() {
            return IFramePlayerOptions.ColorUtils;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        ColorUtils = new IFramePlayerOptions(new Builder().ColorUtilsCompanion, defaultConstructorMarker);
    }

    public final String toString() {
        String string = this.FlutterError.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "");
        return string;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions$Builder;", "", "<init>", "()V", "", "p0", "", "p1", "", "FlutterError", "(Ljava/lang/String;I)V", "()Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions$Builder;", "Lorg/json/JSONObject;", "ColorUtils", "Lorg/json/JSONObject;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 2, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public final JSONObject ColorUtilsCompanion;

        public Builder() {
            JSONObject jSONObject = new JSONObject();
            this.ColorUtilsCompanion = jSONObject;
            FlutterError("autoplay", 0);
            FlutterError("controls", 0);
            FlutterError("enablejsapi", 1);
            FlutterError("fs", 0);
            try {
                jSONObject.put("origin", "https://www.youtube.com");
                FlutterError(LinkHeader.Parameters.Rel, 0);
                FlutterError("showinfo", 0);
                FlutterError("iv_load_policy", 3);
                FlutterError("modestbranding", 1);
                FlutterError("cc_load_policy", 0);
            } catch (JSONException unused) {
                StringBuilder sb = new StringBuilder("Illegal JSON value ");
                sb.append("origin");
                sb.append(": ");
                sb.append("https://www.youtube.com");
                throw new RuntimeException(sb.toString());
            }
        }

        public final Builder FlutterError() {
            FlutterError("controls", 1);
            return this;
        }

        private final void FlutterError(String p0, int p1) {
            try {
                this.ColorUtilsCompanion.put(p0, p1);
            } catch (JSONException unused) {
                StringBuilder sb = new StringBuilder("Illegal JSON value ");
                sb.append(p0);
                sb.append(": ");
                sb.append(p1);
                throw new RuntimeException(sb.toString());
            }
        }
    }
}
