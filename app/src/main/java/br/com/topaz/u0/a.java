package br.com.topaz.u0;

import android.content.Context;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a i;
    private final Context a;
    private final br.com.topaz.n.a b;
    private final br.com.topaz.f1.b c;
    private PrintWriter d;
    private f e;
    private File f;
    private String g = new br.com.topaz.y0.f().getFileName();
    private c h;

    public void b(c cVar) {
        this.h = cVar;
    }

    public e b() {
        synchronized (this) {
            PrintWriter printWriter = this.d;
            if (printWriter != null) {
                printWriter.close();
                this.d = null;
            }
            e eVar = new e();
            if (this.e == null) {
                return eVar;
            }
            try {
                File fileA = a(this.g);
                if (fileA.exists()) {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(fileA));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        eVar.a(new String(this.b.a(this.c.a(line))));
                    }
                }
            } catch (Exception unused) {
            }
            if (this.h != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.h.b());
                sb.append(this.h.a());
                eVar.a(sb.toString());
            }
            return eVar;
        }
    }

    public void a(c cVar) {
        synchronized (this) {
            f fVar = this.e;
            if (fVar == null) {
                return;
            }
            if (a(fVar.b())) {
                return;
            }
            try {
                br.com.topaz.n.a aVar = this.b;
                StringBuilder sb = new StringBuilder();
                sb.append(cVar.b());
                sb.append(cVar.a());
                a(cVar.getFileName(), this.c.a(aVar.b(sb.toString().getBytes())));
            } catch (Exception unused) {
            }
        }
    }

    public void a() {
        synchronized (a.class) {
            try {
                File fileA = a(this.g);
                if (fileA.exists()) {
                    PrintWriter printWriter = this.d;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    this.d = null;
                    fileA.delete();
                    this.f = null;
                    this.h = null;
                }
            } catch (Exception unused) {
            }
        }
    }

    private boolean a(int i2) {
        long length = a(this.g).length();
        c cVar = this.h;
        if (cVar != null) {
            length += (long) cVar.a().length();
        }
        return length > ((long) i2);
    }

    private void a(String str, String str2) {
        File fileA = a(str);
        if (this.d == null || !fileA.exists() || this.d.checkError()) {
            if (!fileA.exists() && !fileA.createNewFile()) {
                return;
            } else {
                this.d = new PrintWriter((Writer) new BufferedWriter(new FileWriter(fileA, true)), true);
            }
        }
        this.d.println(str2);
    }

    private File a(String str) {
        if (this.f == null) {
            this.f = new File(this.a.getCacheDir(), str);
        }
        return this.f;
    }

    public static a a(Context context, f fVar, br.com.topaz.n.a aVar, br.com.topaz.f1.b bVar) {
        if (i == null) {
            i = new a(context, fVar, aVar, bVar);
        }
        return i;
    }

    private a(Context context, f fVar, br.com.topaz.n.a aVar, br.com.topaz.f1.b bVar) {
        this.a = context;
        this.e = fVar;
        this.b = aVar;
        this.c = bVar;
    }
}
