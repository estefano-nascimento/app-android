package br.com.topaz.e0;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class o extends br.com.topaz.d1.a {
    private final n b;
    private final PreferenceStorage c;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (this.b.f()) {
                l lVarY = this.c.y();
                if (System.currentTimeMillis() - lVarY.b() < this.b.e()) {
                    return;
                }
                lVarY.a().clear();
                Iterator<String> it = this.b.b().iterator();
                while (it.hasNext()) {
                    a(new File(it.next()), lVarY, 0);
                }
                if (lVarY.a().isEmpty()) {
                    return;
                }
                lVarY.a(System.currentTimeMillis());
                this.c.a(lVarY);
            }
        } catch (Exception unused) {
        }
    }

    private void a(File[] fileArr, int i, l lVar) {
        int i2 = 0;
        for (File file : fileArr) {
            if (file.isDirectory()) {
                if (this.b.c() == 0 || i < this.b.c()) {
                    i++;
                    a(file, lVar, i);
                }
            } else if (this.b.d() == 0 || i2 < this.b.d()) {
                i2++;
                lVar.a().add(file.getAbsolutePath());
            }
        }
    }

    private void a(File file, l lVar, int i) {
        File[] fileArrListFiles;
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        a(fileArrListFiles, i, lVar);
    }

    public o(br.com.topaz.x.a aVar, n nVar, PreferenceStorage preferenceStorage) {
        super(aVar);
        this.b = nVar;
        this.c = preferenceStorage;
    }
}
