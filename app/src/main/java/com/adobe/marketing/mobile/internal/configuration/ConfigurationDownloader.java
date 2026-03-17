package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\t\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;", "", "<init>", "()V", "", "url", "Lkotlin/Function1;", "", "", "completionCallback", "download", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/adobe/marketing/mobile/services/HttpConnecting;", "response", "handleDownloadResponse", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/services/HttpConnecting;)Ljava/util/Map;", "Ljava/io/InputStream;", "metadata", "processDownloadedConfig", "(Ljava/lang/String;Ljava/io/InputStream;Ljava/util/Map;)Ljava/util/Map;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigurationDownloader {
    public static final String CONFIG_CACHE_NAME = "config";
    private static final int DEFAULT_CONNECTION_TIMEOUT_SECONDS = 10;
    private static final int DEFAULT_READ_TIMEOUT_SECONDS = 10;
    public static final String HTTP_HEADER_ETAG = "ETag";
    public static final String HTTP_HEADER_IF_MODIFIED_SINCE = "If-Modified-Since";
    public static final String HTTP_HEADER_IF_NONE_MATCH = "If-None-Match";
    public static final String HTTP_HEADER_LAST_MODIFIED = "Last-Modified";
    public static final String LOG_TAG = "ConfigurationDownloader";

    public final void download(final String url, final Function1<? super Map<String, ? extends Object>, Unit> completionCallback) {
        String str;
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(completionCallback, "");
        if (!UrlUtils.isValidUrl(url)) {
            completionCallback.invoke(null);
            return;
        }
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(CONFIG_CACHE_NAME, url);
        HashMap map = new HashMap();
        if (cacheResult != null) {
            Map<String, String> metadata = cacheResult.getMetadata();
            if (metadata == null || (str = metadata.get("ETag")) == null) {
                str = "";
            }
            map.put("If-None-Match", str);
            Map<String, String> metadata2 = cacheResult.getMetadata();
            String str2 = metadata2 != null ? metadata2.get("Last-Modified") : null;
            long j = 0;
            if (str2 != null) {
                try {
                    j = Long.parseLong(str2);
                } catch (NumberFormatException unused) {
                }
            }
            TimeZone timeZone = TimeZone.getTimeZone("GMT");
            Intrinsics.checkNotNullExpressionValue(timeZone, "");
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            map.put("If-Modified-Since", TimeUtils.getRFC2822Date(j, timeZone, locale));
        }
        ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(url, HttpMethod.GET, null, map, 10, 10), new NetworkCallback() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                ConfigurationDownloader.download$lambda$0(this.f$0, url, completionCallback, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void download$lambda$0(ConfigurationDownloader configurationDownloader, String str, Function1 function1, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(configurationDownloader, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Map<String, Object> mapHandleDownloadResponse = configurationDownloader.handleDownloadResponse(str, httpConnecting);
        if (httpConnecting != null) {
            httpConnecting.close();
        }
        function1.invoke(mapHandleDownloadResponse);
    }

    private final Map<String, Object> handleDownloadResponse(String url, HttpConnecting response) {
        if (response == null) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Received a null response.", new Object[0]);
            return null;
        }
        int responseCode = response.getResponseCode();
        if (responseCode != 200) {
            if (responseCode == 304) {
                StringBuilder sb = new StringBuilder("Configuration from ");
                sb.append(url);
                sb.append(" has not been modified. Fetching from cache.");
                Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
                CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(CONFIG_CACHE_NAME, url);
                return processDownloadedConfig(url, cacheResult != null ? cacheResult.getData() : null, cacheResult != null ? cacheResult.getMetadata() : null);
            }
            StringBuilder sb2 = new StringBuilder("Download result :");
            sb2.append(response.getResponseCode());
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb2.toString(), new Object[0]);
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String responsePropertyValue = response.getResponsePropertyValue("Last-Modified");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNullExpressionValue(timeZone, "");
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "");
        Date rFC2822Date = TimeUtils.parseRFC2822Date(responsePropertyValue, timeZone, locale);
        if (rFC2822Date == null) {
            rFC2822Date = new Date(0L);
        }
        linkedHashMap.put("Last-Modified", String.valueOf(rFC2822Date.getTime()));
        String responsePropertyValue2 = response.getResponsePropertyValue("ETag");
        linkedHashMap.put("ETag", responsePropertyValue2 != null ? responsePropertyValue2 : "");
        return processDownloadedConfig(url, response.getInputStream(), linkedHashMap);
    }

    private final Map<String, Object> processDownloadedConfig(String url, InputStream response, Map<String, String> metadata) {
        String asString = StreamUtils.readAsString(response);
        if (asString == null) {
            return null;
        }
        if (asString.length() == 0) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Downloaded configuration is empty.", new Object[0]);
            return MapsKt.emptyMap();
        }
        try {
            Map<String, Object> map = JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
            byte[] bytes = asString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            ServiceProvider.getInstance().getCacheService().set(CONFIG_CACHE_NAME, url, new CacheEntry(new ByteArrayInputStream(bytes), CacheExpiry.never(), metadata));
            return map;
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Exception processing downloaded configuration ");
            sb.append(e);
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
    }
}
