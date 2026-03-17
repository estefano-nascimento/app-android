package com.tencent.could.component.common.ai.log;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ b b;

    public a(b bVar, String str) {
        this.b = bVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        b bVar = this.b;
        if (bVar.d == null) {
            return;
        }
        if (!bVar.a.isUseExternalFile() || com.tencent.could.component.common.ai.utils.a.a(this.b.d.get())) {
            String str = this.a;
            if (TextUtils.isEmpty(str) || (fileArrListFiles = new File(str).listFiles()) == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (!file.isDirectory()) {
                    try {
                        if (file.lastModified() < System.currentTimeMillis() - this.b.a.getFileOutTime() && !file.delete()) {
                            file.getCanonicalPath();
                        }
                    } catch (IOException e) {
                        e.getMessage();
                    }
                }
            }
        }
    }
}
