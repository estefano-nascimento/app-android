package br.com.xpinc.mobile.commons.documentfile.data;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.documentfile.provider.DocumentFile;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.RemovedDirectoryException;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.SaveDocumentFileException;
import com.dynatrace.android.agent.Global;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.maybe.MaybeFilterSingle;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0018J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0013\u0010\u001aJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u001bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u001cJ\u0017\u0010\n\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0018\u0010\u000e\u001a\u0006*\u00020!0!8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "Landroid/content/Context;", "p0", "Landroid/content/SharedPreferences;", "p1", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "Lio/reactivex/Single;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "", "ColorUtils", "(Ljava/lang/String;)Z", "", "IsEnabledMessage", "(Landroid/net/Uri;)V", "ColorUtilsCompanion", "Ljava/io/InputStream;", "p2", "p3", "Landroidx/documentfile/provider/DocumentFile;", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;Landroid/net/Uri;)Lio/reactivex/Single;", "Ljava/io/File;", "(Ljava/lang/String;Ljava/io/InputStream;)Lio/reactivex/Single;", "(Ljava/io/File;Ljava/io/InputStream;)V", "(Landroidx/documentfile/provider/DocumentFile;Ljava/io/InputStream;)V", "(Landroid/net/Uri;)Z", "Landroid/content/Context;", "FlutterError", "Landroid/content/SharedPreferences;", "Landroid/content/ContentResolver;", "()Landroid/content/ContentResolver;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DocumentFileRepositoryImpl implements DocumentFileRepository {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~i5;
        int i10 = (~(i7 | i8 | i9)) | (~(i2 | i3));
        int i11 = ~(i5 | i3);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i3);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i2 + i3 + i6 + (1349231875 * i4) + (1735201104 * i);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i2) + 1558183936 + (237349861 * i3) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i6) + ((-1337982976) * i4) + (469762048 * i) + (1272971264 * i16);
        int i18 = ((i2 * 236314795) - 374860141) + (i3 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i6 * 236313959) + (i4 * (-66979019)) + (i * (-1872492752)) + (i16 * (-417333248));
        int i19 = i17 + (i18 * i18 * 639631360);
        if (i19 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 == 3) {
            final DocumentFileRepositoryImpl documentFileRepositoryImpl = (DocumentFileRepositoryImpl) objArr[0];
            int i20 = 2 % 2;
            Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String strColorUtils;
                    int i21 = 2 % 2;
                    int i22 = FlutterError + 45;
                    IsEnabledMessageCompanion = i22 % 128;
                    if (i22 % 2 == 0) {
                        strColorUtils = DocumentFileRepositoryImpl.ColorUtils(this.IsEnabledMessage);
                        int i23 = 93 / 0;
                    } else {
                        strColorUtils = DocumentFileRepositoryImpl.ColorUtils(this.IsEnabledMessage);
                    }
                    int i24 = IsEnabledMessageCompanion + 53;
                    FlutterError = i24 % 128;
                    int i25 = i24 % 2;
                    return strColorUtils;
                }
            });
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl$$ExternalSyntheticLambda4
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws NoUriPermissionsException {
                    int i21 = 2 % 2;
                    int i22 = ColorUtils + 21;
                    IsEnabledMessage = i22 % 128;
                    int i23 = i22 % 2;
                    DocumentFileRepositoryImpl documentFileRepositoryImpl2 = this.FlutterError;
                    String str = (String) obj;
                    if (i23 == 0) {
                        return DocumentFileRepositoryImpl.IsEnabledMessageCompanion(documentFileRepositoryImpl2, str);
                    }
                    DocumentFileRepositoryImpl.IsEnabledMessageCompanion(documentFileRepositoryImpl2, str);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Single map = singleFromCallable.map(new Function() { // from class: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i21 = 2 % 2;
                    int i22 = IsEnabledMessageCompanion + 87;
                    ColorUtilsCompanion = i22 % 128;
                    int i23 = i22 % 2;
                    Uri uriColorUtilsCompanion = DocumentFileRepositoryImpl.ColorUtilsCompanion(function1, obj);
                    int i24 = IsEnabledMessageCompanion + 99;
                    ColorUtilsCompanion = i24 % 128;
                    int i25 = i24 % 2;
                    return uriColorUtilsCompanion;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "");
            int i21 = ColorUtils + 117;
            IsEnabledMessage = i21 % 128;
            int i22 = i21 % 2;
            return map;
        }
        Uri uri = (Uri) objArr[0];
        int i23 = 2 % 2;
        int i24 = ColorUtils + 3;
        IsEnabledMessage = i24 % 128;
        int i25 = i24 % 2;
        String strDecode = Uri.decode(uri.toString());
        Intrinsics.checkNotNullExpressionValue(strDecode, "");
        boolean zEndsWith$default = i25 != 0 ? StringsKt.endsWith$default(strDecode, Global.COLON, false, 5, (Object) null) : StringsKt.endsWith$default(strDecode, Global.COLON, false, 2, (Object) null);
        int i26 = ColorUtils + 15;
        IsEnabledMessage = i26 % 128;
        int i27 = i26 % 2;
        return Boolean.valueOf(zEndsWith$default);
    }

    @Inject
    public DocumentFileRepositoryImpl(Context context, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.FlutterError = context;
        this.IsEnabledMessage = sharedPreferences;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DocumentFileRepositoryImpl documentFileRepositoryImpl = (DocumentFileRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ContentResolver contentResolver = documentFileRepositoryImpl.FlutterError.getContentResolver();
        int i4 = ColorUtils + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return contentResolver;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002f A[PHI: r5
      0x002f: PHI (r5v6 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:21:0x002c, B:18:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String ColorUtilsCompanion(br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "document_file_permission_uri"
            java.lang.String r4 = ""
            if (r1 != 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            android.content.SharedPreferences r5 = r5.IsEnabledMessage
            java.lang.String r5 = r5.getString(r3, r2)
            r1 = 70
            int r1 = r1 / 0
            if (r5 != 0) goto L2f
            goto L30
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            android.content.SharedPreferences r5 = r5.IsEnabledMessage
            java.lang.String r5 = r5.getString(r3, r2)
            if (r5 != 0) goto L2f
            goto L30
        L2f:
            r4 = r5
        L30:
            int r5 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils
            int r5 = r5 + 37
            int r1 = r5 % 128
            br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage = r1
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtilsCompanion(br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl):java.lang.String");
    }

    private static final Uri ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Uri uri = (Uri) function1.invoke(obj);
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return uri;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0022, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r12) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0033, code lost:
    
        if ((!kotlin.text.StringsKt.isBlank(r12)) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005b, code lost:
    
        if (((java.lang.Boolean) IsEnabledMessage(io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), -434645616, 434645617, io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), new java.lang.Object[]{r11, r12}, io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils())).booleanValue() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        r11 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils + 1;
        br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        if ((r11 % 2) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        r11 = android.net.Uri.parse(r12);
        r12 = 15 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
    
        r11 = android.net.Uri.parse(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        r12 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils + 93;
        br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage = r12 % 128;
        r12 = r12 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        throw new br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        throw new br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final android.net.Uri IsEnabledMessage(br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl r11, java.lang.String r12) throws br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            r1 = r12
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r4 = 60
            int r4 = r4 / r3
            if (r1 != 0) goto L83
            goto L35
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            r1 = r12
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ r2
            if (r1 == 0) goto L83
        L35:
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r3] = r11
            r9[r2] = r12
            int r8 = io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils()
            int r10 = io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils()
            int r7 = io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils()
            int r4 = io.reactivex.internal.operators.maybe.MaybeFilterSingle.FilterMaybeObserver.ColorUtils()
            r5 = -434645616(0xffffffffe617d590, float:-1.7925422E23)
            r6 = 434645617(0x19e82a71, float:2.400538E-23)
            java.lang.Object r11 = IsEnabledMessage(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L7d
            int r11 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils
            int r11 = r11 + r2
            int r1 = r11 % 128
            br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage = r1
            int r11 = r11 % r0
            if (r11 == 0) goto L6f
            android.net.Uri r11 = android.net.Uri.parse(r12)
            r12 = 15
            int r12 = r12 / r3
            goto L73
        L6f:
            android.net.Uri r11 = android.net.Uri.parse(r12)
        L73:
            int r12 = br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.ColorUtils
            int r12 = r12 + 93
            int r1 = r12 % 128
            br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage = r1
            int r12 = r12 % r0
            return r11
        L7d:
            br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException r11 = new br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException
            r11.<init>()
            throw r11
        L83:
            br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException r11 = new br.com.xpinc.mobile.commons.documentfile.data.model.exception.NoUriPermissionsException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl.IsEnabledMessage(br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl, java.lang.String):android.net.Uri");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DocumentFileRepositoryImpl documentFileRepositoryImpl = (DocumentFileRepositoryImpl) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        int iColorUtils2 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        List<UriPermission> persistedUriPermissions = ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils, new Object[]{documentFileRepositoryImpl}, iColorUtils2)).getPersistedUriPermissions();
        Intrinsics.checkNotNullExpressionValue(persistedUriPermissions, "");
        for (UriPermission uriPermission : persistedUriPermissions) {
            String string = uriPermission.getUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            if (Intrinsics.areEqual(string, str) && uriPermission.isWritePermission() && uriPermission.isReadPermission()) {
                int i4 = IsEnabledMessage + 125;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
        }
        return false;
    }

    private final void IsEnabledMessage(Uri p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = this.IsEnabledMessage.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putString("document_file_permission_uri", p0.toString());
        editorEdit.apply();
        int iColorUtils = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        int iColorUtils2 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils, new Object[]{this}, iColorUtils2)).takePersistableUriPermission(p0, 3);
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(Uri p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = this.IsEnabledMessage.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putString("document_file_permission_uri", null);
        editorEdit.apply();
        int iColorUtils = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        int iColorUtils2 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils, new Object[]{this}, iColorUtils2)).releasePersistableUriPermission(p0, 3);
        int i4 = ColorUtils + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository
    public final Single<DocumentFile> ColorUtils(final String p0, final String p1, final InputStream p2, final Uri p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Single<DocumentFile> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl$$ExternalSyntheticLambda0
            private static int ToggleMessageCompanion = 1;
            private static int WakelockPlusApiCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() throws InaccessibleRootException, RemovedDirectoryException, SaveDocumentFileException, FileNotFoundException {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 105;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DocumentFileRepositoryImpl.IsEnabledMessageCompanion(this.FlutterError, p3, p1, p0, p2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DocumentFile documentFileIsEnabledMessageCompanion = DocumentFileRepositoryImpl.IsEnabledMessageCompanion(this.FlutterError, p3, p1, p0, p2);
                int i4 = WakelockPlusApiCompanion + 121;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 40 / 0;
                }
                return documentFileIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
        return singleFromCallable;
    }

    private static final DocumentFile ColorUtils(DocumentFileRepositoryImpl documentFileRepositoryImpl, Uri uri, String str, String str2, InputStream inputStream) throws InaccessibleRootException, RemovedDirectoryException, SaveDocumentFileException, FileNotFoundException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(documentFileRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(uri, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(inputStream, "");
        Object[] objArr = {uri};
        if (((Boolean) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 630218458, -630218458, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, MaybeFilterSingle.FilterMaybeObserver.ColorUtils())).booleanValue()) {
            documentFileRepositoryImpl.ColorUtilsCompanion(uri);
            throw new InaccessibleRootException();
        }
        documentFileRepositoryImpl.IsEnabledMessage(uri);
        DocumentFile documentFileIsEnabledMessageCompanion = DocumentFile.IsEnabledMessageCompanion(documentFileRepositoryImpl.FlutterError, uri);
        if (!documentFileIsEnabledMessageCompanion.IsEnabledMessage()) {
            documentFileRepositoryImpl.ColorUtilsCompanion(uri);
            throw new RemovedDirectoryException();
        }
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DocumentFile documentFileIsEnabledMessage = documentFileIsEnabledMessageCompanion.IsEnabledMessage(str, str2);
        if (documentFileIsEnabledMessage != null) {
            int i4 = ColorUtils + 93;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                documentFileIsEnabledMessage.ColorUtilsCompanion();
                throw null;
            }
            if (documentFileIsEnabledMessage.ColorUtilsCompanion()) {
                documentFileRepositoryImpl.IsEnabledMessage(documentFileIsEnabledMessage, inputStream);
                int i5 = IsEnabledMessage + 73;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return documentFileIsEnabledMessage;
            }
        }
        documentFileRepositoryImpl.ColorUtilsCompanion(uri);
        throw new SaveDocumentFileException();
    }

    @Override // br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository
    public final Single<File> ColorUtilsCompanion(final String p0, final InputStream p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<File> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                File fileColorUtilsCompanion = DocumentFileRepositoryImpl.ColorUtilsCompanion(p0, this, p1);
                int i5 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return fileColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final File ColorUtils(String str, DocumentFileRepositoryImpl documentFileRepositoryImpl, InputStream inputStream) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(documentFileRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(inputStream, "");
        File fileCreateTempFile = File.createTempFile("temp", str, documentFileRepositoryImpl.FlutterError.getCacheDir());
        if (fileCreateTempFile == null || (!fileCreateTempFile.canWrite())) {
            throw new SaveDocumentFileException();
        }
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        documentFileRepositoryImpl.IsEnabledMessage(fileCreateTempFile, inputStream);
        return fileCreateTempFile;
    }

    private static final File IsEnabledMessage(DocumentFileRepositoryImpl documentFileRepositoryImpl, String str, InputStream inputStream) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(documentFileRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(inputStream, "");
        File file = new File(documentFileRepositoryImpl.FlutterError.getCacheDir(), str);
        file.createNewFile();
        if (!file.canWrite()) {
            throw new SaveDocumentFileException();
        }
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        documentFileRepositoryImpl.IsEnabledMessage(file, inputStream);
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return file;
    }

    private final void IsEnabledMessage(File p0, InputStream p1) throws FileNotFoundException {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
            int iColorUtils2 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
            ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils, new Object[]{this}, iColorUtils2)).openFileDescriptor(Uri.fromFile(p0), "w");
            throw null;
        }
        int iColorUtils3 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        int iColorUtils4 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils3, new Object[]{this}, iColorUtils4)).openFileDescriptor(Uri.fromFile(p0), "w");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            int i3 = ColorUtils + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        FileOutputStream fileOutputStream = parcelFileDescriptorOpenFileDescriptor;
        try {
            fileOutputStream = new FileOutputStream(fileOutputStream.getFileDescriptor());
            try {
                ByteStreamsKt.copyTo$default(p1, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(fileOutputStream, null);
            } finally {
            }
        } finally {
        }
    }

    private final void IsEnabledMessage(DocumentFile p0, InputStream p1) throws FileNotFoundException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri uriFlutterError = p0.FlutterError();
        Intrinsics.checkNotNullExpressionValue(uriFlutterError, "");
        int iColorUtils = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        int iColorUtils2 = MaybeFilterSingle.FilterMaybeObserver.ColorUtils();
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = ((ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), iColorUtils, new Object[]{this}, iColorUtils2)).openFileDescriptor(uriFlutterError, "w");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        FileOutputStream fileOutputStream = parcelFileDescriptorOpenFileDescriptor;
        try {
            fileOutputStream = new FileOutputStream(fileOutputStream.getFileDescriptor());
            try {
                ByteStreamsKt.copyTo$default(p1, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(fileOutputStream, null);
            } finally {
            }
        } finally {
        }
    }

    @Override // br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository
    public final Single<Uri> IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (Single) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 271512458, -271512455, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    private static boolean IsEnabledMessageCompanion(Uri p0) {
        Object[] objArr = {p0};
        return ((Boolean) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 630218458, -630218458, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, MaybeFilterSingle.FilterMaybeObserver.ColorUtils())).booleanValue();
    }

    private final ContentResolver ColorUtils() {
        Object[] objArr = {this};
        return (ContentResolver) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), 1351971495, -1351971493, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, MaybeFilterSingle.FilterMaybeObserver.ColorUtils());
    }

    private final boolean ColorUtils(String p0) {
        Object[] objArr = {this, p0};
        return ((Boolean) IsEnabledMessage(MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), -434645616, 434645617, MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), MaybeFilterSingle.FilterMaybeObserver.ColorUtils(), objArr, MaybeFilterSingle.FilterMaybeObserver.ColorUtils())).booleanValue();
    }

    static {
        int i = FlutterError + 63;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Uri IsEnabledMessageCompanion(DocumentFileRepositoryImpl documentFileRepositoryImpl, String str) throws NoUriPermissionsException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri uriIsEnabledMessage = IsEnabledMessage(documentFileRepositoryImpl, str);
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uriIsEnabledMessage;
    }

    public static /* synthetic */ String ColorUtils(DocumentFileRepositoryImpl documentFileRepositoryImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(documentFileRepositoryImpl);
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static /* synthetic */ File ColorUtilsCompanion(DocumentFileRepositoryImpl documentFileRepositoryImpl, String str, InputStream inputStream) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        File fileIsEnabledMessage = IsEnabledMessage(documentFileRepositoryImpl, str, inputStream);
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fileIsEnabledMessage;
    }

    public static /* synthetic */ Uri ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri uriColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return uriColorUtils;
    }

    public static /* synthetic */ DocumentFile IsEnabledMessageCompanion(DocumentFileRepositoryImpl documentFileRepositoryImpl, Uri uri, String str, String str2, InputStream inputStream) throws InaccessibleRootException, RemovedDirectoryException, SaveDocumentFileException, FileNotFoundException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DocumentFile documentFileColorUtils = ColorUtils(documentFileRepositoryImpl, uri, str, str2, inputStream);
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        int i5 = ColorUtils + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return documentFileColorUtils;
    }

    public static /* synthetic */ File ColorUtilsCompanion(String str, DocumentFileRepositoryImpl documentFileRepositoryImpl, InputStream inputStream) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(str, documentFileRepositoryImpl, inputStream);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        File fileColorUtils = ColorUtils(str, documentFileRepositoryImpl, inputStream);
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return fileColorUtils;
    }
}
