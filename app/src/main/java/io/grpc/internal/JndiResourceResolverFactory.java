package io.grpc.internal;

import io.grpc.internal.DnsNameResolver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

/* JADX INFO: loaded from: classes10.dex */
final class JndiResourceResolverFactory implements DnsNameResolver.ResourceResolverFactory {

    @Nullable
    private static final Throwable JNDI_UNAVAILABILITY_CAUSE = initJndi();

    interface RecordFetcher {
        List<String> ColorUtilsCompanion(String str, String str2) throws NamingException;
    }

    @Nullable
    private static Throwable initJndi() {
        try {
            Class.forName("javax.naming.directory.InitialDirContext");
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            return null;
        } catch (ClassNotFoundException e) {
            return e;
        } catch (Error e2) {
            return e2;
        } catch (RuntimeException e3) {
            return e3;
        }
    }

    @Override // io.grpc.internal.DnsNameResolver.ResourceResolverFactory
    @Nullable
    public final DnsNameResolver.ResourceResolver newResourceResolver() {
        if (unavailabilityCause() != null) {
            return null;
        }
        return new JndiResourceResolver(new JndiRecordFetcher());
    }

    static final class JndiResourceResolver implements DnsNameResolver.ResourceResolver {
        private static final Logger ColorUtils = Logger.getLogger(JndiResourceResolver.class.getName());
        private static final Pattern ColorUtilsCompanion = Pattern.compile("\\s+");
        private final RecordFetcher IsEnabledMessageCompanion;

        public JndiResourceResolver(RecordFetcher recordFetcher) {
            this.IsEnabledMessageCompanion = recordFetcher;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // io.grpc.internal.DnsNameResolver.ResourceResolver
        public final List<String> IsEnabledMessageCompanion(String str) throws NamingException {
            Logger logger = ColorUtils;
            if (logger.isLoggable(Level.FINER)) {
                logger.log(Level.FINER, "About to query TXT records for {0}", new Object[]{str});
            }
            RecordFetcher recordFetcher = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("dns:///");
            sb.append(str);
            List<String> listColorUtilsCompanion = recordFetcher.ColorUtilsCompanion("TXT", sb.toString());
            if (logger.isLoggable(Level.FINER)) {
                logger.log(Level.FINER, "Found {0} TXT records", new Object[]{Integer.valueOf(listColorUtilsCompanion.size())});
            }
            ArrayList arrayList = new ArrayList(listColorUtilsCompanion.size());
            for (String str2 : listColorUtilsCompanion) {
                StringBuilder sb2 = new StringBuilder(str2.length());
                int i = 0;
                boolean z = false;
                while (i < str2.length()) {
                    char cCharAt = str2.charAt(i);
                    if (z) {
                        if (cCharAt == '\"') {
                            z = false;
                        } else {
                            if (cCharAt == '\\') {
                                i++;
                                cCharAt = str2.charAt(i);
                            }
                            sb2.append(cCharAt);
                        }
                    } else if (cCharAt != ' ') {
                        if (cCharAt == '\"') {
                            z = true;
                        } else {
                            sb2.append(cCharAt);
                        }
                    }
                    i++;
                }
                arrayList.add(sb2.toString());
            }
            return Collections.unmodifiableList(arrayList);
        }
    }

    static final class JndiRecordFetcher implements RecordFetcher {
        JndiRecordFetcher() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void FlutterError(NamingEnumeration<?> namingEnumeration, NamingException namingException) throws NamingException {
            try {
                namingEnumeration.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        private static void ColorUtilsCompanion(DirContext dirContext, NamingException namingException) throws NamingException {
            try {
                dirContext.close();
                throw namingException;
            } catch (NamingException unused) {
                throw namingException;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: javax.naming.NamingException */
        @Override // io.grpc.internal.JndiResourceResolverFactory.RecordFetcher
        public final List<String> ColorUtilsCompanion(String str, String str2) throws NamingException {
            if (JndiResourceResolverFactory.JNDI_UNAVAILABILITY_CAUSE == null) {
                String[] strArr = {str};
                ArrayList arrayList = new ArrayList();
                Hashtable hashtable = new Hashtable();
                hashtable.put("com.sun.jndi.ldap.connect.timeout", "5000");
                hashtable.put("com.sun.jndi.ldap.read.timeout", "5000");
                InitialDirContext initialDirContext = new InitialDirContext(hashtable);
                try {
                    NamingEnumeration all = initialDirContext.getAttributes(str2, strArr).getAll();
                    while (all.hasMore()) {
                        try {
                            NamingEnumeration all2 = ((Attribute) all.next()).getAll();
                            while (all2.hasMore()) {
                                try {
                                    arrayList.add(String.valueOf(all2.next()));
                                } catch (NamingException e) {
                                    FlutterError(all2, e);
                                }
                            }
                            all2.close();
                        } catch (NamingException e2) {
                            FlutterError(all, e2);
                            all.close();
                            initialDirContext.close();
                            return arrayList;
                        }
                    }
                    all.close();
                } catch (NamingException e3) {
                    ColorUtilsCompanion((DirContext) initialDirContext, e3);
                }
                initialDirContext.close();
                return arrayList;
            }
            throw new UnsupportedOperationException("JNDI is not currently available", JndiResourceResolverFactory.JNDI_UNAVAILABILITY_CAUSE);
        }
    }

    @Override // io.grpc.internal.DnsNameResolver.ResourceResolverFactory
    @Nullable
    public final Throwable unavailabilityCause() {
        return JNDI_UNAVAILABILITY_CAUSE;
    }
}
