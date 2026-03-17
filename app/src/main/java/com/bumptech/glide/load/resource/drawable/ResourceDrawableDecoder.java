package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {
    public final Context IsEnabledMessage;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<Drawable> IsEnabledMessageCompanion(Uri uri, int i, int i2, Options options) throws IOException {
        Uri uri2 = uri;
        Context contextColorUtilsCompanion = ColorUtilsCompanion(uri2, uri2.getAuthority());
        return NonOwnedDrawableResource.IsEnabledMessageCompanion(DrawableDecoderCompat.FlutterError(this.IsEnabledMessage, contextColorUtilsCompanion, IsEnabledMessageCompanion(contextColorUtilsCompanion, uri2)));
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Uri uri, Options options) throws IOException {
        return uri.getScheme().equals("android.resource");
    }

    public ResourceDrawableDecoder(Context context) {
        this.IsEnabledMessage = context.getApplicationContext();
    }

    public Context ColorUtilsCompanion(Uri uri, String str) {
        if (str.equals(this.IsEnabledMessage.getPackageName())) {
            return this.IsEnabledMessage;
        }
        try {
            return this.IsEnabledMessage.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.IsEnabledMessage.getPackageName())) {
                return this.IsEnabledMessage;
            }
            StringBuilder sb = new StringBuilder("Failed to obtain context or unrecognized Uri format for: ");
            sb.append(uri);
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    public static int IsEnabledMessageCompanion(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() != 2) {
            if (pathSegments.size() == 1) {
                return ColorUtils(uri);
            }
            StringBuilder sb = new StringBuilder("Unrecognized Uri format: ");
            sb.append(uri);
            throw new IllegalArgumentException(sb.toString());
        }
        List<String> pathSegments2 = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments2.get(0);
        String str2 = pathSegments2.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, EventMetricsAggregator.TECHNOLOGY_TYPE);
        }
        if (identifier != 0) {
            return identifier;
        }
        StringBuilder sb2 = new StringBuilder("Failed to find resource id for: ");
        sb2.append(uri);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static int ColorUtils(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder("Unrecognized Uri format: ");
            sb.append(uri);
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }
}
