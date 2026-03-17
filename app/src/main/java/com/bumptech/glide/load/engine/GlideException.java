package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GlideException extends Exception {
    private static final StackTraceElement[] ColorUtilsCompanion = new StackTraceElement[0];
    public Exception ColorUtils;
    Class<?> FlutterError;
    Key IsEnabledMessage;
    DataSource IsEnabledMessageCompanion;
    private final List<Throwable> WakelockPlusApi;
    private String WakelockPlusApiCompanion;

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public GlideException(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public GlideException(String str, List<Throwable> list) {
        this.WakelockPlusApiCompanion = str;
        setStackTrace(ColorUtilsCompanion);
        this.WakelockPlusApi = list;
    }

    public final void IsEnabledMessage(Throwable th, List<Throwable> list) {
        if (th instanceof GlideException) {
            Iterator<Throwable> it = ((GlideException) th).WakelockPlusApi.iterator();
            while (it.hasNext()) {
                IsEnabledMessage(it.next(), list);
            }
            return;
        }
        list.add(th);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.WakelockPlusApiCompanion);
        String string3 = "";
        if (this.FlutterError != null) {
            StringBuilder sb2 = new StringBuilder(", ");
            sb2.append(this.FlutterError);
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        if (this.IsEnabledMessageCompanion != null) {
            StringBuilder sb3 = new StringBuilder(", ");
            sb3.append(this.IsEnabledMessageCompanion);
            string2 = sb3.toString();
        } else {
            string2 = "";
        }
        sb.append(string2);
        if (this.IsEnabledMessage != null) {
            StringBuilder sb4 = new StringBuilder(", ");
            sb4.append(this.IsEnabledMessage);
            string3 = sb4.toString();
        }
        sb.append(string3);
        ArrayList arrayList = new ArrayList();
        IsEnabledMessage(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" causes:");
        }
        for (Throwable th : arrayList) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    private static void ColorUtilsCompanion(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    static final class IndentedAppendable implements Appendable {
        private boolean ColorUtils = true;
        private final Appendable ColorUtilsCompanion;

        IndentedAppendable(Appendable appendable) {
            this.ColorUtilsCompanion = appendable;
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c) throws IOException {
            if (this.ColorUtils) {
                this.ColorUtils = false;
                this.ColorUtilsCompanion.append("  ");
            }
            this.ColorUtils = c == '\n';
            this.ColorUtilsCompanion.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            return append(charSequence, 0, charSequence.length());
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z = false;
            if (this.ColorUtils) {
                this.ColorUtils = false;
                this.ColorUtilsCompanion.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.ColorUtils = z;
            this.ColorUtilsCompanion.append(charSequence, i, i2);
            return this;
        }
    }

    private static void ColorUtils(List<Throwable> list, Appendable appendable) {
        try {
            int size = list.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
                Throwable th = list.get(i);
                if (th instanceof GlideException) {
                    GlideException glideException = (GlideException) th;
                    ColorUtilsCompanion(glideException, appendable);
                    ColorUtils(glideException.WakelockPlusApi, new IndentedAppendable(appendable));
                } else {
                    ColorUtilsCompanion(th, appendable);
                }
                i = i2;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        ColorUtilsCompanion(this, printStream);
        ColorUtils(this.WakelockPlusApi, new IndentedAppendable(printStream));
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        ColorUtilsCompanion(this, printWriter);
        ColorUtils(this.WakelockPlusApi, new IndentedAppendable(printWriter));
    }
}
