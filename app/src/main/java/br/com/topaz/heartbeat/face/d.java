package br.com.topaz.heartbeat.face;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.media.ExifInterface;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.dynatrace.android.agent.AdkSettings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    private List<a> a = new ArrayList();
    private Map<String, String> b = new HashMap();
    private Context c;
    private int d;
    private int e;

    public class a {
        private String a;
        private Bitmap b;
        private String c;
        private int d;
        private int e;
        private boolean f;
        private int g;

        public boolean g() {
            return this.f;
        }

        public String f() {
            return this.a;
        }

        public int e() {
            return this.e;
        }

        public int d() {
            return this.g;
        }

        public a c(int i) {
            this.e = i;
            return this;
        }

        public Bitmap c() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public a b(int i) {
            this.g = i;
            return this;
        }

        public a a(boolean z) {
            this.f = z;
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public a a(int i) {
            this.d = i;
            return this;
        }

        public int a() {
            return this.d;
        }

        public a() {
        }
    }

    public d b(String str, String str2) {
        this.b.put(str, str2);
        return this;
    }

    public d b(int i) {
        this.d = i;
        return this;
    }

    public int b() {
        return this.d;
    }

    public byte[] a(Bitmap bitmap) throws Throwable {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            b(canvas, it.next());
        }
        byte[] bArrB = b(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        return bArrB;
    }

    public void a(int i) {
        this.e = i;
    }

    public d a(Context context) {
        this.c = context;
        return this;
    }

    public a a() {
        a aVar = new a();
        this.a.add(aVar);
        return aVar;
    }

    private byte[] b(Bitmap bitmap) throws Throwable {
        File file;
        if (this.b.size() > 0 || this.c != null) {
            StringBuilder sb = new StringBuilder("tmp-");
            sb.append(System.currentTimeMillis());
            sb.append(ListViewHelper.IMAGE_TYPE);
            try {
                file = new File(this.c.getCacheDir(), sb.toString());
            } catch (Exception unused) {
                file = null;
            } catch (Throwable th) {
                th = th;
                file = null;
            }
            try {
                file.createNewFile();
                byte[] bArrA = br.com.topaz.f1.c.a(bitmap, b());
                bitmap.recycle();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(bArrA);
                fileOutputStream.flush();
                fileOutputStream.close();
                ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                for (String str : this.b.keySet()) {
                    exifInterface.setAttribute(str, this.b.get(str));
                }
                exifInterface.saveAttributes();
                FileInputStream fileInputStream = new FileInputStream(file);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                fileInputStream.read(bArr, 0, length);
                fileInputStream.close();
                try {
                    if (!file.exists()) {
                        throw null;
                    }
                    file.delete();
                    throw null;
                } catch (Exception unused2) {
                    return bArr;
                }
            } catch (Exception unused3) {
                if (file == null) {
                    throw null;
                }
                try {
                    if (!file.exists()) {
                        throw null;
                    }
                    file.delete();
                    throw null;
                } catch (Exception unused4) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (file == null) {
                    throw null;
                }
                try {
                    if (!file.exists()) {
                        throw null;
                    }
                    file.delete();
                    throw null;
                } catch (Exception unused5) {
                    throw th;
                }
            }
        }
        return br.com.topaz.f1.c.a(bitmap, b());
    }

    private void b(Canvas canvas, a aVar) {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(aVar.b()));
        paint.setAlpha(aVar.a());
        paint.setTextSize(aVar.e());
        paint.setAntiAlias(true);
        paint.setUnderlineText(aVar.g());
        Point pointA = a(canvas, aVar);
        if (aVar.f() != null) {
            canvas.drawText(aVar.f(), pointA.x, pointA.y, paint);
        } else {
            canvas.drawBitmap(aVar.c(), pointA.x, pointA.y, paint);
        }
    }

    public static String a(String str, String str2) {
        String upperCase = new BigInteger(str2, 16).xor(new BigInteger(str, 16)).toString(16).toUpperCase();
        while (upperCase.length() < 16) {
            StringBuilder sb = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
            sb.append(upperCase);
            upperCase = sb.toString();
        }
        return upperCase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        if (r1 == 9) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Point a(android.graphics.Canvas r9, br.com.topaz.heartbeat.face.d.a r10) {
        /*
            r8 = this;
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            r1 = 120(0x78, float:1.68E-43)
            r0.y = r1
            int r1 = r10.d()
            r2 = 4
            r3 = 6
            r4 = 2
            if (r1 >= r2) goto L2b
            int r1 = r9.getHeight()
            int r1 = r1 / r4
            r0.y = r1
            java.lang.String r1 = r10.f()
            if (r1 != 0) goto L4c
            int r1 = r0.y
            android.graphics.Bitmap r2 = r10.c()
            int r2 = r2.getHeight()
            int r2 = r2 / r4
            goto L49
        L2b:
            int r1 = r10.d()
            if (r1 <= r3) goto L4c
            int r1 = r9.getHeight()
            int r1 = r1 + (-100)
            r0.y = r1
            java.lang.String r1 = r10.f()
            if (r1 != 0) goto L4c
            int r1 = r0.y
            android.graphics.Bitmap r2 = r10.c()
            int r2 = r2.getHeight()
        L49:
            int r1 = r1 - r2
            r0.y = r1
        L4c:
            r1 = 50
            r0.x = r1
            int r1 = r10.d()
            if (r1 == r4) goto L8b
            r2 = 3
            if (r1 == r2) goto L66
            r2 = 5
            if (r1 == r2) goto L8b
            if (r1 == r3) goto L66
            r2 = 8
            if (r1 == r2) goto L8b
            r2 = 9
            if (r1 != r2) goto Lc5
        L66:
            java.lang.String r1 = r10.f()
            if (r1 == 0) goto L7c
            java.lang.String r10 = r10.f()
            int r10 = r10.length()
            int r10 = r10 * 12
            int r9 = r9.getWidth()
            int r9 = r9 / r4
            goto Lc2
        L7c:
            int r9 = r9.getWidth()
            int r9 = r9 / r4
            android.graphics.Bitmap r10 = r10.c()
            int r10 = r10.getWidth()
            int r10 = r10 / r4
            goto Lc2
        L8b:
            java.lang.String r1 = r10.f()
            if (r1 == 0) goto Lb4
            java.lang.String r1 = r10.f()
            int r1 = r1.length()
            int r10 = r10.e()
            double r2 = (double) r10
            r4 = 4598715651500560876(0x3fd1eb851eb851ec, double:0.28)
            double r2 = r2 * r4
            double r4 = (double) r1
            r6 = 4611235658464650854(0x3ffe666666666666, double:1.9)
            double r4 = r4 * r6
            double r2 = r2 * r4
            int r10 = (int) r2
            int r10 = r10 + 80
            int r9 = r9.getWidth()
            goto Lc2
        Lb4:
            int r9 = r9.getWidth()
            int r9 = r9 + (-80)
            android.graphics.Bitmap r10 = r10.c()
            int r10 = r10.getWidth()
        Lc2:
            int r9 = r9 - r10
            r0.x = r9
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.heartbeat.face.d.a(android.graphics.Canvas, br.com.topaz.heartbeat.face.d$a):android.graphics.Point");
    }
}
