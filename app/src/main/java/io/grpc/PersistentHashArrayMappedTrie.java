package io.grpc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class PersistentHashArrayMappedTrie {

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface Node<K, V> {
        int ColorUtilsCompanion();

        Node<K, V> FlutterError(K k, V v, int i, int i2);
    }

    private PersistentHashArrayMappedTrie() {
    }

    public static <K, V> Node<K, V> ColorUtils(Node<K, V> node, K k, V v) {
        if (node == null) {
            return new Leaf(k, v);
        }
        return node.FlutterError(k, v, k.hashCode(), 0);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Leaf<K, V> implements Node<K, V> {
        private final V ColorUtils;
        private final K IsEnabledMessage;

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final int ColorUtilsCompanion() {
            return 1;
        }

        public Leaf(K k, V v) {
            this.IsEnabledMessage = k;
            this.ColorUtils = v;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final Node<K, V> FlutterError(K k, V v, int i, int i2) {
            int iHashCode = this.IsEnabledMessage.hashCode();
            if (iHashCode != i) {
                return CompressedIndex.FlutterError(new Leaf(k, v), i, this, iHashCode, i2);
            }
            if (this.IsEnabledMessage == k) {
                return new Leaf(k, v);
            }
            return new CollisionLeaf(this.IsEnabledMessage, this.ColorUtils, k, v);
        }

        public final String toString() {
            return String.format("Leaf(key=%s value=%s)", this.IsEnabledMessage, this.ColorUtils);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class CollisionLeaf<K, V> implements Node<K, V> {
        private final V[] ColorUtils;
        private final K[] IsEnabledMessage;

        CollisionLeaf(K k, V v, K k2, V v2) {
            this(new Object[]{k, k2}, new Object[]{v, v2});
        }

        private CollisionLeaf(K[] kArr, V[] vArr) {
            this.IsEnabledMessage = kArr;
            this.ColorUtils = vArr;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final int ColorUtilsCompanion() {
            return this.ColorUtils.length;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final Node<K, V> FlutterError(K k, V v, int i, int i2) {
            K[] kArr;
            int i3 = 0;
            int iHashCode = this.IsEnabledMessage[0].hashCode();
            if (iHashCode != i) {
                return CompressedIndex.FlutterError(new Leaf(k, v), i, this, iHashCode, i2);
            }
            while (true) {
                kArr = this.IsEnabledMessage;
                if (i3 >= kArr.length) {
                    i3 = -1;
                    break;
                }
                if (kArr[i3] == k) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                Object[] objArrCopyOf = Arrays.copyOf(kArr, kArr.length);
                Object[] objArrCopyOf2 = Arrays.copyOf(this.ColorUtils, this.IsEnabledMessage.length);
                objArrCopyOf[i3] = k;
                objArrCopyOf2[i3] = v;
                return new CollisionLeaf(objArrCopyOf, objArrCopyOf2);
            }
            Object[] objArrCopyOf3 = Arrays.copyOf(kArr, kArr.length + 1);
            Object[] objArrCopyOf4 = Arrays.copyOf(this.ColorUtils, this.IsEnabledMessage.length + 1);
            K[] kArr2 = this.IsEnabledMessage;
            objArrCopyOf3[kArr2.length] = k;
            objArrCopyOf4[kArr2.length] = v;
            return new CollisionLeaf(objArrCopyOf3, objArrCopyOf4);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CollisionLeaf(");
            for (int i = 0; i < this.ColorUtils.length; i++) {
                sb.append("(key=");
                sb.append(this.IsEnabledMessage[i]);
                sb.append(" value=");
                sb.append(this.ColorUtils[i]);
                sb.append(") ");
            }
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class CompressedIndex<K, V> implements Node<K, V> {
        final int ColorUtilsCompanion;
        final Node<K, V>[] FlutterError;
        private final int IsEnabledMessageCompanion;

        private CompressedIndex(int i, Node<K, V>[] nodeArr, int i2) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = nodeArr;
            this.IsEnabledMessageCompanion = i2;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final Node<K, V> FlutterError(K k, V v, int i, int i2) {
            int i3 = 1 << ((i >>> i2) & 31);
            int iBitCount = Integer.bitCount(this.ColorUtilsCompanion & (i3 - 1));
            int i4 = this.ColorUtilsCompanion;
            if ((i4 & i3) == 0) {
                Node<K, V>[] nodeArr = this.FlutterError;
                Node[] nodeArr2 = new Node[nodeArr.length + 1];
                System.arraycopy(nodeArr, 0, nodeArr2, 0, iBitCount);
                nodeArr2[iBitCount] = new Leaf(k, v);
                Node<K, V>[] nodeArr3 = this.FlutterError;
                System.arraycopy(nodeArr3, iBitCount, nodeArr2, iBitCount + 1, nodeArr3.length - iBitCount);
                return new CompressedIndex(i4 | i3, nodeArr2, this.IsEnabledMessageCompanion + 1);
            }
            Node<K, V>[] nodeArr4 = this.FlutterError;
            Node[] nodeArr5 = (Node[]) Arrays.copyOf(nodeArr4, nodeArr4.length);
            Node<K, V> nodeFlutterError = this.FlutterError[iBitCount].FlutterError(k, v, i, i2 + 5);
            nodeArr5[iBitCount] = nodeFlutterError;
            return new CompressedIndex(this.ColorUtilsCompanion, nodeArr5, (this.IsEnabledMessageCompanion + nodeFlutterError.ColorUtilsCompanion()) - this.FlutterError[iBitCount].ColorUtilsCompanion());
        }

        static <K, V> Node<K, V> FlutterError(Node<K, V> node, int i, Node<K, V> node2, int i2, int i3) {
            int i4 = (i >>> i3) & 31;
            int i5 = 1 << i4;
            int i6 = (i2 >>> i3) & 31;
            int i7 = 1 << i6;
            if (i5 == i7) {
                Node nodeFlutterError = FlutterError(node, i, node2, i2, i3 + 5);
                return new CompressedIndex(i5, new Node[]{nodeFlutterError}, nodeFlutterError.ColorUtilsCompanion());
            }
            if (i4 > i6) {
                node2 = node;
                node = node2;
            }
            return new CompressedIndex(i5 | i7, new Node[]{node, node2}, node.ColorUtilsCompanion() + node2.ColorUtilsCompanion());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CompressedIndex(");
            sb.append(String.format("bitmap=%s ", Integer.toBinaryString(this.ColorUtilsCompanion)));
            for (Node<K, V> node : this.FlutterError) {
                sb.append(node);
                sb.append(" ");
            }
            sb.append(")");
            return sb.toString();
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
