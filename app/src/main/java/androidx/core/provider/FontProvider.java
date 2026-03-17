package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class FontProvider {
    private static final Comparator<byte[]> FlutterError = new Comparator() { // from class: androidx.core.provider.FontProvider$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return FontProvider.ColorUtilsCompanion((byte[]) obj, (byte[]) obj2);
        }
    };

    private FontProvider() {
    }

    static FontsContractCompat.FontFamilyResult ColorUtilsCompanion(Context context, FontRequest fontRequest, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        List<List<byte[]>> listIsEnabledMessage;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = fontRequest.IsEnabledMessageCompanion;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            StringBuilder sb = new StringBuilder("No package found for authority: ");
            sb.append(str);
            throw new PackageManager.NameNotFoundException(sb.toString());
        }
        if (!providerInfoResolveContentProvider.packageName.equals(fontRequest.IsEnabledMessage)) {
            StringBuilder sb2 = new StringBuilder("Found content provider ");
            sb2.append(str);
            sb2.append(", but package was not ");
            sb2.append(fontRequest.IsEnabledMessage);
            throw new PackageManager.NameNotFoundException(sb2.toString());
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        Collections.sort(arrayList, FlutterError);
        if (fontRequest.ColorUtils == null) {
            listIsEnabledMessage = FontResourcesParserCompat.IsEnabledMessage(resources, fontRequest.FlutterError);
        } else {
            listIsEnabledMessage = fontRequest.ColorUtils;
        }
        int i = 0;
        loop1: while (true) {
            if (i >= listIsEnabledMessage.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList(listIsEnabledMessage.get(i));
            Collections.sort(arrayList2, FlutterError);
            if (arrayList.size() == arrayList2.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                        break;
                    }
                }
                break loop1;
            }
            i++;
        }
        if (providerInfoResolveContentProvider == null) {
            return FontsContractCompat.FontFamilyResult.ColorUtils(1, null);
        }
        return FontsContractCompat.FontFamilyResult.ColorUtils(0, ColorUtils(context, fontRequest, providerInfoResolveContentProvider.authority, cancellationSignal));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.core.provider.FontsContractCompat.FontInfo[] ColorUtils(android.content.Context r21, androidx.core.provider.FontRequest r22, java.lang.String r23, android.os.CancellationSignal r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontProvider.ColorUtils(android.content.Context, androidx.core.provider.FontRequest, java.lang.String, android.os.CancellationSignal):androidx.core.provider.FontsContractCompat$FontInfo[]");
    }

    static /* synthetic */ int ColorUtilsCompanion(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }

    interface ContentQueryWrapper {
        Cursor FlutterError(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void FlutterError();

        /* JADX INFO: renamed from: androidx.core.provider.FontProvider$ContentQueryWrapper$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static ContentQueryWrapper ColorUtils(Context context, Uri uri) {
                return Build.VERSION.SDK_INT < 24 ? new ContentQueryWrapperApi16Impl(context, uri) : new ContentQueryWrapperApi24Impl(context, uri);
            }
        }
    }

    static class ContentQueryWrapperApi16Impl implements ContentQueryWrapper {
        private final ContentProviderClient IsEnabledMessage;

        ContentQueryWrapperApi16Impl(Context context, Uri uri) {
            this.IsEnabledMessage = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public Cursor FlutterError(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.IsEnabledMessage;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void FlutterError() {
            ContentProviderClient contentProviderClient = this.IsEnabledMessage;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    static class ContentQueryWrapperApi24Impl implements ContentQueryWrapper {
        private final ContentProviderClient ColorUtils;

        ContentQueryWrapperApi24Impl(Context context, Uri uri) {
            this.ColorUtils = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public Cursor FlutterError(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.ColorUtils;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void FlutterError() {
            ContentProviderClient contentProviderClient = this.ColorUtils;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }
}
