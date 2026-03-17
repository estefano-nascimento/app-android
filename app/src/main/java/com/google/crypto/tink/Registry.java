package com.google.crypto.tink;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveSet;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Registry {
    private static final Logger logger = Logger.getLogger(Registry.class.getName());
    private static final ConcurrentMap<String, Catalogue<?>> catalogueMap = new ConcurrentHashMap();
    private static final Set<Class<?>> ALLOWED_PRIMITIVES = Collections.unmodifiableSet(createAllowedPrimitives());

    static void reset() {
        synchronized (Registry.class) {
            KeyManagerRegistry.resetGlobalInstanceTestOnly();
            MutablePrimitiveRegistry.resetGlobalInstanceTestOnly();
            catalogueMap.clear();
        }
    }

    @Deprecated
    public static void addCatalogue(String str, Catalogue<?> catalogue) throws GeneralSecurityException {
        synchronized (Registry.class) {
            if (str == null) {
                throw new IllegalArgumentException("catalogueName must be non-null.");
            }
            if (catalogue == null) {
                throw new IllegalArgumentException("catalogue must be non-null.");
            }
            ConcurrentMap<String, Catalogue<?>> concurrentMap = catalogueMap;
            if (concurrentMap.containsKey(str.toLowerCase(Locale.US))) {
                if (!catalogue.getClass().getName().equals(concurrentMap.get(str.toLowerCase(Locale.US)).getClass().getName())) {
                    Logger logger2 = logger;
                    StringBuilder sb = new StringBuilder("Attempted overwrite of a catalogueName catalogue for name ");
                    sb.append(str);
                    logger2.warning(sb.toString());
                    StringBuilder sb2 = new StringBuilder("catalogue for name ");
                    sb2.append(str);
                    sb2.append(" has been already registered");
                    throw new GeneralSecurityException(sb2.toString());
                }
            }
            concurrentMap.put(str.toLowerCase(Locale.US), catalogue);
        }
    }

    @Deprecated
    public static Catalogue<?> getCatalogue(String str) throws GeneralSecurityException {
        if (str == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        Catalogue<?> catalogue = catalogueMap.get(str.toLowerCase(Locale.US));
        if (catalogue != null) {
            return catalogue;
        }
        String string = String.format("no catalogue found for %s. ", str);
        if (str.toLowerCase(Locale.US).startsWith("tinkaead")) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("Maybe call AeadConfig.register().");
            string = sb.toString();
        }
        if (str.toLowerCase(Locale.US).startsWith("tinkdeterministicaead")) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append("Maybe call DeterministicAeadConfig.register().");
            string = sb2.toString();
        } else if (str.toLowerCase(Locale.US).startsWith("tinkstreamingaead")) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append("Maybe call StreamingAeadConfig.register().");
            string = sb3.toString();
        } else if (str.toLowerCase(Locale.US).startsWith("tinkhybriddecrypt") || str.toLowerCase(Locale.US).startsWith("tinkhybridencrypt")) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string);
            sb4.append("Maybe call HybridConfig.register().");
            string = sb4.toString();
        } else if (str.toLowerCase(Locale.US).startsWith("tinkmac")) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append("Maybe call MacConfig.register().");
            string = sb5.toString();
        } else if (str.toLowerCase(Locale.US).startsWith("tinkpublickeysign") || str.toLowerCase(Locale.US).startsWith("tinkpublickeyverify")) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append("Maybe call SignatureConfig.register().");
            string = sb6.toString();
        } else if (str.toLowerCase(Locale.US).startsWith("tink")) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append("Maybe call TinkConfig.register().");
            string = sb7.toString();
        }
        throw new GeneralSecurityException(string);
    }

    public static <P> void registerKeyManager(KeyManager<P> keyManager) throws GeneralSecurityException {
        synchronized (Registry.class) {
            registerKeyManager((KeyManager) keyManager, true);
        }
    }

    private static Set<Class<?>> createAllowedPrimitives() {
        HashSet hashSet = new HashSet();
        hashSet.add(Aead.class);
        hashSet.add(DeterministicAead.class);
        hashSet.add(StreamingAead.class);
        hashSet.add(HybridEncrypt.class);
        hashSet.add(HybridDecrypt.class);
        hashSet.add(Mac.class);
        hashSet.add(Prf.class);
        hashSet.add(PublicKeySign.class);
        hashSet.add(PublicKeyVerify.class);
        return hashSet;
    }

    public static <P> void registerKeyManager(KeyManager<P> keyManager, boolean z) throws GeneralSecurityException {
        synchronized (Registry.class) {
            if (keyManager == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            if (!ALLOWED_PRIMITIVES.contains(keyManager.getPrimitiveClass())) {
                StringBuilder sb = new StringBuilder("Registration of key managers for class ");
                sb.append(keyManager.getPrimitiveClass());
                sb.append(" has been disabled. Please file an issue on https://github.com/tink-crypto/tink-java");
                throw new GeneralSecurityException(sb.toString());
            }
            if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.isCompatible()) {
                throw new GeneralSecurityException("Registering key managers is not supported in FIPS mode");
            }
            KeyManagerRegistry.globalInstance().registerKeyManager(keyManager, z);
        }
    }

    @Deprecated
    public static <P> void registerKeyManager(String str, KeyManager<P> keyManager) throws GeneralSecurityException {
        synchronized (Registry.class) {
            registerKeyManager(str, keyManager, true);
        }
    }

    @Deprecated
    public static <P> void registerKeyManager(String str, KeyManager<P> keyManager, boolean z) throws GeneralSecurityException {
        synchronized (Registry.class) {
            if (keyManager == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            if (!str.equals(keyManager.getKeyType())) {
                StringBuilder sb = new StringBuilder("Manager does not support key type ");
                sb.append(str);
                sb.append(".");
                throw new GeneralSecurityException(sb.toString());
            }
            registerKeyManager(keyManager, z);
        }
    }

    @Deprecated
    public static <P> KeyManager<P> getKeyManager(String str, Class<P> cls) throws GeneralSecurityException {
        return KeyManagerRegistry.globalInstance().getKeyManager(str, cls);
    }

    @Deprecated
    public static KeyManager<?> getUntypedKeyManager(String str) throws GeneralSecurityException {
        return KeyManagerRegistry.globalInstance().getUntypedKeyManager(str);
    }

    @Deprecated
    public static KeyData newKeyData(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws GeneralSecurityException {
        KeyData keyDataNewKeyData;
        synchronized (Registry.class) {
            KeyManager<?> untypedKeyManager = KeyManagerRegistry.globalInstance().getUntypedKeyManager(keyTemplate.getTypeUrl());
            if (KeyManagerRegistry.globalInstance().isNewKeyAllowed(keyTemplate.getTypeUrl())) {
                keyDataNewKeyData = untypedKeyManager.newKeyData(keyTemplate.getValue());
            } else {
                StringBuilder sb = new StringBuilder("newKey-operation not permitted for key type ");
                sb.append(keyTemplate.getTypeUrl());
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return keyDataNewKeyData;
    }

    @Deprecated
    public static KeyData newKeyData(KeyTemplate keyTemplate) throws GeneralSecurityException {
        KeyData keyDataNewKeyData;
        synchronized (Registry.class) {
            try {
                keyDataNewKeyData = newKeyData(com.google.crypto.tink.proto.KeyTemplate.parseFrom(TinkProtoParametersFormat.serialize(keyTemplate.toParameters()), ExtensionRegistryLite.getEmptyRegistry()));
            } catch (InvalidProtocolBufferException e) {
                throw new GeneralSecurityException("Failed to parse serialized parameters", e);
            }
        }
        return keyDataNewKeyData;
    }

    @Deprecated
    public static MessageLite newKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws GeneralSecurityException {
        MessageLite messageLiteNewKey;
        synchronized (Registry.class) {
            KeyManager<?> untypedKeyManager = getUntypedKeyManager(keyTemplate.getTypeUrl());
            if (KeyManagerRegistry.globalInstance().isNewKeyAllowed(keyTemplate.getTypeUrl())) {
                messageLiteNewKey = untypedKeyManager.newKey(keyTemplate.getValue());
            } else {
                StringBuilder sb = new StringBuilder("newKey-operation not permitted for key type ");
                sb.append(keyTemplate.getTypeUrl());
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return messageLiteNewKey;
    }

    @Deprecated
    public static MessageLite newKey(String str, MessageLite messageLite) throws GeneralSecurityException {
        MessageLite messageLiteNewKey;
        synchronized (Registry.class) {
            KeyManager<?> untypedKeyManager = getUntypedKeyManager(str);
            if (KeyManagerRegistry.globalInstance().isNewKeyAllowed(str)) {
                messageLiteNewKey = untypedKeyManager.newKey(messageLite);
            } else {
                StringBuilder sb = new StringBuilder("newKey-operation not permitted for key type ");
                sb.append(str);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return messageLiteNewKey;
    }

    @Deprecated
    public static KeyData getPublicKeyData(String str, ByteString byteString) throws GeneralSecurityException {
        KeyManager<?> untypedKeyManager = getUntypedKeyManager(str);
        if (!(untypedKeyManager instanceof PrivateKeyManager)) {
            StringBuilder sb = new StringBuilder("manager for key type ");
            sb.append(str);
            sb.append(" is not a PrivateKeyManager");
            throw new GeneralSecurityException(sb.toString());
        }
        return ((PrivateKeyManager) untypedKeyManager).getPublicKeyData(byteString);
    }

    @Deprecated
    public static <P> P getPrimitive(String str, MessageLite messageLite, Class<P> cls) throws GeneralSecurityException {
        return KeyManagerRegistry.globalInstance().getKeyManager(str, cls).getPrimitive(messageLite.toByteString());
    }

    public static <P> P getPrimitive(String str, ByteString byteString, Class<P> cls) throws GeneralSecurityException {
        return KeyManagerRegistry.globalInstance().getKeyManager(str, cls).getPrimitive(byteString);
    }

    public static <P> P getPrimitive(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) getPrimitive(str, ByteString.copyFrom(bArr), cls);
    }

    public static <P> P getPrimitive(KeyData keyData, Class<P> cls) throws GeneralSecurityException {
        return (P) getPrimitive(keyData.getTypeUrl(), keyData.getValue(), cls);
    }

    static <KeyT extends Key, P> P getFullPrimitive(KeyT keyt, Class<P> cls) throws GeneralSecurityException {
        return (P) MutablePrimitiveRegistry.globalInstance().getPrimitive(keyt, cls);
    }

    public static <B, P> P wrap(PrimitiveSet<B> primitiveSet, Class<P> cls) throws GeneralSecurityException {
        return (P) MutablePrimitiveRegistry.globalInstance().wrap(primitiveSet, cls);
    }

    public static <P> P wrap(PrimitiveSet<P> primitiveSet) throws GeneralSecurityException {
        return (P) wrap(primitiveSet, primitiveSet.getPrimitiveClass());
    }

    public static List<String> keyTemplates() {
        List<String> names;
        synchronized (Registry.class) {
            names = MutableParametersRegistry.globalInstance().getNames();
        }
        return names;
    }

    @Nullable
    public static Class<?> getInputPrimitive(Class<?> cls) {
        try {
            return MutablePrimitiveRegistry.globalInstance().getInputPrimitiveClass(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public static void restrictToFipsIfEmpty() throws GeneralSecurityException {
        synchronized (Registry.class) {
            KeyManagerRegistry.globalInstance().restrictToFipsIfEmptyAndGlobalInstance();
        }
    }

    private Registry() {
    }
}
