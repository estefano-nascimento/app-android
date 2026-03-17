package androidx.print;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.pdf.PrintedPdfDocument;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class PrintHelper {
    static final boolean ColorUtilsCompanion;
    static final boolean IsEnabledMessageCompanion;
    final Context ColorUtils;
    BitmapFactory.Options FlutterError;
    final Object IsEnabledMessage;
    int WakelockPlusApiCompanion;

    public interface OnPrintFinishCallback {
    }

    class PrintBitmapAdapter extends PrintDocumentAdapter {
        private PrintAttributes ColorUtils;
        private final OnPrintFinishCallback ColorUtilsCompanion;
        final /* synthetic */ PrintHelper FlutterError;
        private final int IsEnabledMessage;
        private final Bitmap IsEnabledMessageCompanion;
        private final String WakelockPlusApi;

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.ColorUtils = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.WakelockPlusApi).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.FlutterError.FlutterError(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    class PrintUriAdapter extends PrintDocumentAdapter {
        Bitmap ColorUtils;
        PrintAttributes ColorUtilsCompanion;
        final int FlutterError;
        final Uri IsEnabledMessage;
        final OnPrintFinishCallback IsEnabledMessageCompanion;
        AsyncTask<Uri, Boolean, Bitmap> Messages_gKt;
        final String ToggleMessage;
        final /* synthetic */ PrintHelper WakelockPlusApi;

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(final PrintAttributes printAttributes, final PrintAttributes printAttributes2, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.ColorUtilsCompanion = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.ColorUtils != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.ToggleMessage).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.Messages_gKt = new AsyncTask<Uri, Boolean, Bitmap>() { // from class: androidx.print.PrintHelper.PrintUriAdapter.1
                    @Override // android.os.AsyncTask
                    protected /* synthetic */ Bitmap doInBackground(Uri[] uriArr) {
                        return IsEnabledMessageCompanion();
                    }

                    @Override // android.os.AsyncTask
                    protected /* synthetic */ void onCancelled(Bitmap bitmap) {
                        layoutResultCallback.onLayoutCancelled();
                        PrintUriAdapter.this.Messages_gKt = null;
                    }

                    @Override // android.os.AsyncTask
                    protected /* synthetic */ void onPostExecute(Bitmap bitmap) {
                        PrintAttributes.MediaSize mediaSize;
                        Bitmap bitmapCreateBitmap = bitmap;
                        super.onPostExecute(bitmapCreateBitmap);
                        if (bitmapCreateBitmap != null && (!PrintHelper.ColorUtilsCompanion || PrintUriAdapter.this.WakelockPlusApi.WakelockPlusApiCompanion == 0)) {
                            synchronized (this) {
                                mediaSize = PrintUriAdapter.this.ColorUtilsCompanion.getMediaSize();
                            }
                            if (mediaSize != null && mediaSize.isPortrait() != PrintHelper.FlutterError(bitmapCreateBitmap)) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(90.0f);
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                            }
                        }
                        PrintUriAdapter.this.ColorUtils = bitmapCreateBitmap;
                        if (bitmapCreateBitmap != null) {
                            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(PrintUriAdapter.this.ToggleMessage).setContentType(1).setPageCount(1).build(), true ^ printAttributes2.equals(printAttributes));
                        } else {
                            layoutResultCallback.onLayoutFailed(null);
                        }
                        PrintUriAdapter.this.Messages_gKt = null;
                    }

                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.print.PrintHelper.PrintUriAdapter.1.1
                            @Override // android.os.CancellationSignal.OnCancelListener
                            public void onCancel() {
                                PrintUriAdapter.this.ColorUtilsCompanion();
                                cancel(false);
                            }
                        });
                    }

                    private Bitmap IsEnabledMessageCompanion() {
                        try {
                            return PrintUriAdapter.this.WakelockPlusApi.ColorUtilsCompanion(PrintUriAdapter.this.IsEnabledMessage);
                        } catch (FileNotFoundException unused) {
                            return null;
                        }
                    }
                }.execute(new Uri[0]);
            }
        }

        final void ColorUtilsCompanion() {
            synchronized (this.WakelockPlusApi.IsEnabledMessage) {
                if (this.WakelockPlusApi.FlutterError != null) {
                    if (Build.VERSION.SDK_INT < 24) {
                        this.WakelockPlusApi.FlutterError.requestCancelDecode();
                    }
                    this.WakelockPlusApi.FlutterError = null;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            ColorUtilsCompanion();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.Messages_gKt;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            Bitmap bitmap = this.ColorUtils;
            if (bitmap != null) {
                bitmap.recycle();
                this.ColorUtils = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.WakelockPlusApi.FlutterError(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    static boolean FlutterError(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    static Matrix FlutterError(int i, int i2, RectF rectF, int i3) {
        float fMin;
        Matrix matrix = new Matrix();
        float f = i;
        float fWidth = rectF.width() / f;
        if (i3 == 2) {
            fMin = Math.max(fWidth, rectF.height() / i2);
        } else {
            fMin = Math.min(fWidth, rectF.height() / i2);
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((rectF.width() - (f * fMin)) / 2.0f, (rectF.height() - (i2 * fMin)) / 2.0f);
        return matrix;
    }

    final Bitmap ColorUtilsCompanion(Uri uri) throws Throwable {
        BitmapFactory.Options options;
        if (uri == null || this.ColorUtils == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        ColorUtilsCompanion(uri, options2);
        int i = options2.outWidth;
        int i2 = options2.outHeight;
        if (i > 0 && i2 > 0) {
            int iMax = Math.max(i, i2);
            int i3 = 1;
            while (iMax > 3500) {
                iMax >>>= 1;
                i3 <<= 1;
            }
            if (i3 > 0 && Math.min(i, i2) / i3 > 0) {
                synchronized (this.IsEnabledMessage) {
                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                    this.FlutterError = options3;
                    options3.inMutable = true;
                    this.FlutterError.inSampleSize = i3;
                    options = this.FlutterError;
                }
                try {
                    Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(uri, options);
                    synchronized (this.IsEnabledMessage) {
                        this.FlutterError = null;
                    }
                    return bitmapColorUtilsCompanion;
                } catch (Throwable th) {
                    synchronized (this.IsEnabledMessage) {
                        this.FlutterError = null;
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    private Bitmap ColorUtilsCompanion(Uri uri, BitmapFactory.Options options) throws Throwable {
        Context context;
        Throwable th;
        InputStream inputStreamOpenInputStream;
        if (uri == null || (context = this.ColorUtils) == null) {
            throw new IllegalArgumentException("bad argument to loadBitmap");
        }
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused) {
                }
            }
            return bitmapDecodeStream;
        } catch (Throwable th3) {
            th = th3;
            inputStream = inputStreamOpenInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
            throw th;
        }
    }

    static Bitmap FlutterError(Bitmap bitmap, int i) {
        if (i != 1) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    final void FlutterError(final PrintAttributes printAttributes, final int i, final Bitmap bitmap, final ParcelFileDescriptor parcelFileDescriptor, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        final PrintAttributes printAttributesBuild;
        if (IsEnabledMessageCompanion) {
            printAttributesBuild = printAttributes;
        } else {
            PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
            if (printAttributes.getColorMode() != 0) {
                minMargins.setColorMode(printAttributes.getColorMode());
            }
            if (printAttributes.getDuplexMode() != 0) {
                minMargins.setDuplexMode(printAttributes.getDuplexMode());
            }
            printAttributesBuild = minMargins.setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        }
        new AsyncTask<Void, Void, Throwable>() { // from class: androidx.print.PrintHelper.1
            @Override // android.os.AsyncTask
            protected /* synthetic */ Throwable doInBackground(Void[] voidArr) {
                return FlutterError();
            }

            @Override // android.os.AsyncTask
            protected /* synthetic */ void onPostExecute(Throwable th) {
                Throwable th2 = th;
                if (cancellationSignal.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                } else if (th2 == null) {
                    writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                } else {
                    writeResultCallback.onWriteFailed(null);
                }
            }

            private Throwable FlutterError() {
                RectF rectF;
                try {
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(PrintHelper.this.ColorUtils, printAttributesBuild);
                    Bitmap bitmapFlutterError = PrintHelper.FlutterError(bitmap, printAttributesBuild.getColorMode());
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    try {
                        PdfDocument.Page pageStartPage = printedPdfDocument.startPage(1);
                        if (PrintHelper.IsEnabledMessageCompanion) {
                            rectF = new RectF(pageStartPage.getInfo().getContentRect());
                        } else {
                            PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(PrintHelper.this.ColorUtils, printAttributes);
                            PdfDocument.Page pageStartPage2 = printedPdfDocument2.startPage(1);
                            RectF rectF2 = new RectF(pageStartPage2.getInfo().getContentRect());
                            printedPdfDocument2.finishPage(pageStartPage2);
                            printedPdfDocument2.close();
                            rectF = rectF2;
                        }
                        Matrix matrixFlutterError = PrintHelper.FlutterError(bitmapFlutterError.getWidth(), bitmapFlutterError.getHeight(), rectF, i);
                        if (!PrintHelper.IsEnabledMessageCompanion) {
                            matrixFlutterError.postTranslate(rectF.left, rectF.top);
                            pageStartPage.getCanvas().clipRect(rectF);
                        }
                        pageStartPage.getCanvas().drawBitmap(bitmapFlutterError, matrixFlutterError, null);
                        printedPdfDocument.finishPage(pageStartPage);
                        if (!cancellationSignal.isCanceled()) {
                            printedPdfDocument.writeTo(new FileOutputStream(parcelFileDescriptor.getFileDescriptor()));
                            printedPdfDocument.close();
                            ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
                            if (parcelFileDescriptor2 != null) {
                                try {
                                    parcelFileDescriptor2.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (bitmapFlutterError != bitmap) {
                                bitmapFlutterError.recycle();
                            }
                            return null;
                        }
                        printedPdfDocument.close();
                        ParcelFileDescriptor parcelFileDescriptor3 = parcelFileDescriptor;
                        if (parcelFileDescriptor3 != null) {
                            try {
                                parcelFileDescriptor3.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (bitmapFlutterError != bitmap) {
                            bitmapFlutterError.recycle();
                        }
                        return null;
                    } finally {
                    }
                } catch (Throwable th) {
                    return th;
                }
            }
        }.execute(new Void[0]);
    }

    static {
        ColorUtilsCompanion = Build.VERSION.SDK_INT > 23;
        IsEnabledMessageCompanion = Build.VERSION.SDK_INT != 23;
    }
}
