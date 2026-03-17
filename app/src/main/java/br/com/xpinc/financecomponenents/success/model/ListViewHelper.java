package br.com.xpinc.financecomponenents.success.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.view.View;
import android.widget.ListView;
import androidx.core.content.FileProvider;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.success.adapter.ReceiptAdapter;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J1\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f0\u001d2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ListViewHelper;", "Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "schedulerFacade", "Landroid/content/Context;", "context", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Landroid/content/Context;)V", "Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "headerView", "Landroid/widget/ListView;", "listView", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;", "receiptAdapter", "Lio/reactivex/Single;", "Landroid/net/Uri;", "generateImageToShare", "(Lbr/com/xpinc/financecomponenents/headerView/HeaderView;Landroid/widget/ListView;Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;)Lio/reactivex/Single;", "Landroid/graphics/Bitmap;", "createBitmap", "(Lbr/com/xpinc/financecomponenents/headerView/HeaderView;Landroid/widget/ListView;Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;)Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "writeBitmapToFile", "(Landroid/graphics/Bitmap;)Ljava/io/File;", Constants.FILE, "getFileUri", "(Ljava/io/File;)Landroid/net/Uri;", "transformListItemsToBitmap", "Lkotlin/Pair;", "", "", "createBitmapFromListView", "(Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;Landroid/widget/ListView;)Lkotlin/Pair;", "Landroid/view/View;", Promotion.ACTION_VIEW, "createBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Landroid/content/Context;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ListViewHelper implements IListViewHelper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IMAGE_QUALITY = 100;
    public static final String IMAGE_TYPE = ".jpg";
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Context context;
    private final SchedulerFacade schedulerFacade;

    @Inject
    public ListViewHelper(SchedulerFacade schedulerFacade, Context context) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.schedulerFacade = schedulerFacade;
        this.context = context;
    }

    public static final /* synthetic */ Uri access$getFileUri(ListViewHelper listViewHelper, File file) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri fileUri = listViewHelper.getFileUri(file);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fileUri;
    }

    public static final /* synthetic */ File access$writeBitmapToFile(ListViewHelper listViewHelper, Bitmap bitmap) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        File fileWriteBitmapToFile = listViewHelper.writeBitmapToFile(bitmap);
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return fileWriteBitmapToFile;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ListViewHelper$Companion;", "", "<init>", "()V", "", "IMAGE_TYPE", "Ljava/lang/String;", "", "IMAGE_QUALITY", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Bitmap generateImageToShare$lambda$0(ListViewHelper listViewHelper, HeaderView headerView, ListView listView, ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(listViewHelper, "");
            Intrinsics.checkNotNullParameter(headerView, "");
            Intrinsics.checkNotNullParameter(listView, "");
            Intrinsics.checkNotNullParameter(receiptAdapter, "");
            listViewHelper.createBitmap(headerView, listView, receiptAdapter);
            throw null;
        }
        Intrinsics.checkNotNullParameter(listViewHelper, "");
        Intrinsics.checkNotNullParameter(headerView, "");
        Intrinsics.checkNotNullParameter(listView, "");
        Intrinsics.checkNotNullParameter(receiptAdapter, "");
        Bitmap bitmapCreateBitmap = listViewHelper.createBitmap(headerView, listView, receiptAdapter);
        int i3 = IsEnabledMessage + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: br.com.xpinc.financecomponenents.success.model.ListViewHelper$generateImageToShare$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Bitmap, File> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        public final File FlutterError(Bitmap bitmap) throws IOException {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(bitmap, "");
            File fileAccess$writeBitmapToFile = ListViewHelper.access$writeBitmapToFile((ListViewHelper) this.receiver, bitmap);
            int i4 = ColorUtils + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return fileAccess$writeBitmapToFile;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ File invoke(Bitmap bitmap) throws IOException {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            File fileFlutterError = FlutterError(bitmap);
            int i4 = ColorUtils + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return fileFlutterError;
            }
            throw null;
        }

        AnonymousClass2(Object obj) {
            super(1, obj, ListViewHelper.class, "writeBitmapToFile", "writeBitmapToFile(Landroid/graphics/Bitmap;)Ljava/io/File;", 0);
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.financecomponenents.success.model.ListViewHelper$generateImageToShare$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<File, Uri> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public final Uri IsEnabledMessageCompanion(File file) {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(file, "");
            Uri uriAccess$getFileUri = ListViewHelper.access$getFileUri((ListViewHelper) this.receiver, file);
            int i4 = ColorUtils + 87;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return uriAccess$getFileUri;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Uri invoke(File file) {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            Object obj = null;
            File file2 = file;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(file2);
                throw null;
            }
            Uri uriIsEnabledMessageCompanion = IsEnabledMessageCompanion(file2);
            int i3 = ColorUtils + 29;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return uriIsEnabledMessageCompanion;
            }
            obj.hashCode();
            throw null;
        }

        AnonymousClass3(Object obj) {
            super(1, obj, ListViewHelper.class, "getFileUri", "getFileUri(Ljava/io/File;)Landroid/net/Uri;", 0);
        }
    }

    private static final File generateImageToShare$lambda$1(Function1 function1, Object obj) {
        File file;
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            file = (File) function1.invoke(obj);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            file = (File) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return file;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Uri generateImageToShare$lambda$2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Uri) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Uri uri = (Uri) function1.invoke(obj);
        int i3 = 54 / 0;
        return uri;
    }

    @Override // br.com.xpinc.financecomponenents.success.model.IListViewHelper
    public final Single<Uri> generateImageToShare(final HeaderView headerView, final ListView listView, final ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(headerView, "");
        Intrinsics.checkNotNullParameter(listView, "");
        Intrinsics.checkNotNullParameter(receiptAdapter, "");
        Single singleSubscribeOn = Single.fromCallable(new Callable() { // from class: br.com.xpinc.financecomponenents.success.model.ListViewHelper$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Bitmap bitmap$r8$lambda$t9M_JIQq8UkFQuAamSNgB4VzjlM = ListViewHelper.$r8$lambda$t9M_JIQq8UkFQuAamSNgB4VzjlM(this.f$0, headerView, listView, receiptAdapter);
                int i5 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return bitmap$r8$lambda$t9M_JIQq8UkFQuAamSNgB4VzjlM;
            }
        }).subscribeOn(this.schedulerFacade.IsEnabledMessage());
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        Single map = singleSubscribeOn.map(new Function() { // from class: br.com.xpinc.financecomponenents.success.model.ListViewHelper$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ListViewHelper.$r8$lambda$HbK43a4gJnBxjGfpl7n98wdjJy8(anonymousClass2, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                File file$r8$lambda$HbK43a4gJnBxjGfpl7n98wdjJy8 = ListViewHelper.$r8$lambda$HbK43a4gJnBxjGfpl7n98wdjJy8(anonymousClass2, obj);
                int i4 = FlutterError + 75;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return file$r8$lambda$HbK43a4gJnBxjGfpl7n98wdjJy8;
            }
        });
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        Single<Uri> singleObserveOn = map.map(new Function() { // from class: br.com.xpinc.financecomponenents.success.model.ListViewHelper$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Uri uri$r8$lambda$CMgGVkCxoEt_tyQOLm5rlIALXZg = ListViewHelper.$r8$lambda$CMgGVkCxoEt_tyQOLm5rlIALXZg(anonymousClass3, obj);
                int i5 = FlutterError + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return uri$r8$lambda$CMgGVkCxoEt_tyQOLm5rlIALXZg;
            }
        }).subscribeOn(this.schedulerFacade.ColorUtils()).observeOn(this.schedulerFacade.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return singleObserveOn;
    }

    private final Bitmap createBitmap(HeaderView headerView, ListView listView, ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Bitmap bitmapTransformListItemsToBitmap = transformListItemsToBitmap(headerView, listView, receiptAdapter);
        bitmapTransformListItemsToBitmap.setHasAlpha(false);
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bitmapTransformListItemsToBitmap;
        }
        throw null;
    }

    private final File writeBitmapToFile(Bitmap bitmap) throws IOException {
        int i = 2 % 2;
        File externalCacheDir = this.context.getExternalCacheDir();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(externalCacheDir);
        sb.append("/");
        sb.append(timeInMillis);
        sb.append(IMAGE_TYPE);
        File file = new File(sb.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        fileOutputStream.close();
        bitmap.recycle();
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return file;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Uri getFileUri(File file) {
        int i = 2 % 2;
        Context context = this.context;
        String packageName = context.getApplicationContext().getPackageName();
        StringBuilder sb = new StringBuilder();
        sb.append(packageName);
        sb.append(".provider");
        Uri uriForFile = FileProvider.getUriForFile(context, sb.toString(), file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "");
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
        return uriForFile;
    }

    private final Bitmap transformListItemsToBitmap(HeaderView headerView, ListView listView, ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Pair<Integer, List<Bitmap>> pairCreateBitmapFromListView = createBitmapFromListView(receiptAdapter, listView);
        int iIntValue = pairCreateBitmapFromListView.getFirst().intValue();
        arrayList.addAll(pairCreateBitmapFromListView.getSecond());
        arrayList.add(0, createBitmapFromView(headerView));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(listView.getMeasuredWidth(), iIntValue + headerView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(2);
        int size = arrayList.size();
        int i2 = 0;
        float height = 0.0f;
        while (i2 < size) {
            int i3 = ColorUtils + 1;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Bitmap bitmap = (Bitmap) arrayList.get(i2);
                canvas.drawBitmap(bitmap, 1.0f, height, paint);
                height *= bitmap.getHeight();
                bitmap.recycle();
                i2 += 22;
            } else {
                Bitmap bitmap2 = (Bitmap) arrayList.get(i2);
                canvas.drawBitmap(bitmap2, 0.0f, height, paint);
                height += bitmap2.getHeight();
                bitmap2.recycle();
                i2++;
            }
        }
        int i4 = ColorUtils + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return bitmapCreateBitmap;
    }

    private final Pair<Integer, List<Bitmap>> createBitmapFromListView(ReceiptAdapter receiptAdapter, ListView listView) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        int count = receiptAdapter.getCount();
        int i2 = 0;
        int measuredHeight = 0;
        while (i2 < count) {
            int i3 = IsEnabledMessage + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            View view = receiptAdapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(listView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(listView.getHeight(), 0));
            view.layout(view.getLeft(), view.getVerticalScrollbarPosition(), view.getMeasuredWidth(), view.getMeasuredHeight());
            arrayList.add(createBitmapFromView(view));
            measuredHeight += view.getMeasuredHeight();
            i2++;
            int i5 = ColorUtils + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return new Pair<>(Integer.valueOf(measuredHeight), arrayList);
    }

    private final Bitmap createBitmapFromView(View view) {
        int i = 2 % 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return bitmapCreateBitmap;
    }

    static {
        int i = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Bitmap $r8$lambda$t9M_JIQq8UkFQuAamSNgB4VzjlM(ListViewHelper listViewHelper, HeaderView headerView, ListView listView, ReceiptAdapter receiptAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return generateImageToShare$lambda$0(listViewHelper, headerView, listView, receiptAdapter);
        }
        generateImageToShare$lambda$0(listViewHelper, headerView, listView, receiptAdapter);
        throw null;
    }

    public static /* synthetic */ File $r8$lambda$HbK43a4gJnBxjGfpl7n98wdjJy8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return generateImageToShare$lambda$1(function1, obj);
        }
        generateImageToShare$lambda$1(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Uri $r8$lambda$CMgGVkCxoEt_tyQOLm5rlIALXZg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Uri uriGenerateImageToShare$lambda$2 = generateImageToShare$lambda$2(function1, obj);
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return uriGenerateImageToShare$lambda$2;
        }
        throw null;
    }
}
