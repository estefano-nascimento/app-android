package org.apache.commons.codec.digest;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
public class Sha2Crypt {
    private static final Pattern IsEnabledMessage = Pattern.compile("^\\$([56])\\$(rounds=(\\d+)\\$)?([\\.\\/a-zA-Z0-9]{1,16}).*");
}
