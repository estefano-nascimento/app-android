package org.bouncycastle.util.io.pem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: loaded from: classes11.dex */
public class PemReader extends BufferedReader {
    private static final String BEGIN = "-----BEGIN ";
    private static final String END = "-----END ";

    public PemObject readPemObject() throws IOException {
        String line;
        String strSubstring;
        int iIndexOf;
        do {
            line = readLine();
            if (line == null) {
                break;
            }
        } while (!line.startsWith(BEGIN));
        if (line == null || (iIndexOf = (strSubstring = line.substring(11)).indexOf(45)) <= 0 || !strSubstring.endsWith("-----") || strSubstring.length() - iIndexOf != 5) {
            return null;
        }
        return loadObject(strSubstring.substring(0, iIndexOf));
    }

    private PemObject loadObject(String str) throws IOException {
        String line;
        StringBuilder sb = new StringBuilder(END);
        sb.append(str);
        String string = sb.toString();
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        while (true) {
            line = readLine();
            if (line != null) {
                int iIndexOf = line.indexOf(58);
                if (iIndexOf < 0) {
                    if (line.indexOf(string) != -1) {
                        break;
                    }
                    stringBuffer.append(line.trim());
                } else {
                    arrayList.add(new PemHeader(line.substring(0, iIndexOf), line.substring(iIndexOf + 1).trim()));
                }
            } else {
                break;
            }
        }
        if (line != null) {
            return new PemObject(str, arrayList, Base64.decode(stringBuffer.toString()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(" not found");
        throw new IOException(sb2.toString());
    }

    public PemReader(Reader reader) {
        super(reader);
    }
}
