package com.appsamurai.storyly.data.managers.network;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonRequest;
import com.google.common.net.HttpHeaders;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends JsonRequest<b> {
    public a(int i, String str, JSONObject jSONObject, Response.Listener<b> listener, Response.ErrorListener errorListener) {
        super(i, str, null, listener, errorListener);
    }

    public final Long a(Map<String, String> map) {
        MatchResult matchResultFind$default;
        String str = map == null ? null : map.get(HttpHeaders.CACHE_CONTROL);
        if (str == null || (matchResultFind$default = Regex.find$default(new Regex("max-age=([0-9]+)"), str, 0, 2, null)) == null) {
            return null;
        }
        String str2 = (String) CollectionsKt.getOrNull(matchResultFind$default.getGroupValues(), 1);
        Long longOrNull = str2 == null ? null : StringsKt.toLongOrNull(str2);
        if (longOrNull == null) {
            return null;
        }
        return Long.valueOf(longOrNull.longValue() * 1000);
    }

    @Override // com.android.volley.toolbox.JsonRequest, com.android.volley.Request
    public Response<b> parseNetworkResponse(NetworkResponse networkResponse) {
        Intrinsics.checkNotNullParameter(networkResponse, "");
        try {
            Long lA = a(networkResponse.headers);
            int i = networkResponse.statusCode;
            if (i == 304) {
                return Response.success(new b(null, networkResponse.headers, i, lA), HttpHeaderParser.IsEnabledMessageCompanion(networkResponse));
            }
            byte[] bArr = networkResponse.data;
            Intrinsics.checkNotNullExpressionValue(bArr, "");
            String strIsEnabledMessageCompanion = HttpHeaderParser.IsEnabledMessageCompanion(networkResponse.headers, "utf-8");
            Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
            Charset charsetForName = Charset.forName(strIsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(charsetForName, "");
            return Response.success(new b(new String(bArr, charsetForName), networkResponse.headers, networkResponse.statusCode, lA), HttpHeaderParser.IsEnabledMessageCompanion(networkResponse));
        } catch (UnsupportedEncodingException e) {
            return Response.error(new ParseError(e));
        } catch (JSONException e2) {
            return Response.error(new ParseError(e2));
        } catch (Exception e3) {
            return Response.error(new VolleyError(e3));
        }
    }
}
