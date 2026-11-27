import java.util.*;

class HuffmanCoding {

    // Node of Huffman Tree
    static class Node {
        char ch;
        int freq;
        Node left, right;
        char minChar;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
            this.minChar = ch;
        }

        Node(Node left, Node right) {
            this.ch = '\0';
            this.freq = left.freq + right.freq;
            this.left = left;
            this.right = right;
            this.minChar = (char) Math.min(
                left.minChar, right.minChar
            );
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    static Map<Character, String> codes = new HashMap<>();

    // Generate Huffman Codes
    static void generateCodes(Node root, String code) {

        if (root == null)
            return;

        if (root.isLeaf()) {
            codes.put(root.ch,
                code.isEmpty() ? "0" : code);
            return;
        }

        generateCodes(root.left, code + "0");
        generateCodes(root.right, code + "1");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the message: ");
        String message = sc.nextLine();

        // Step 1: Calculate character frequencies
        Map<Character, Integer> frequency =
            new TreeMap<>();

        for (char ch : message.toCharArray()) {
            frequency.put(ch,
                frequency.getOrDefault(ch, 0) + 1);
        }

        System.out.println("\nCharacter Frequencies:");

        for (char ch : frequency.keySet()) {
            System.out.println(ch + " : " +
                frequency.get(ch));
        }

        // Step 2: Create Priority Queue
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> {
                int result = Integer.compare(a.freq, b.freq);
                if (result == 0)
                    result = Character.compare(
                        a.minChar, b.minChar);
                return result;
            }
        );

        for (char ch : frequency.keySet()) {
            pq.add(new Node(ch, frequency.get(ch)));
        }

        // Step 3: Construct Huffman Tree
        while (pq.size() > 1) {

            Node left = pq.poll();
            Node right = pq.poll();

            Node parent = new Node(left, right);

            pq.add(parent);
        }

        Node root = pq.poll();

        // Step 4: Generate Huffman Codes
        generateCodes(root, "");

        System.out.println("\nHuffman Codes:");

        for (char ch : frequency.keySet()) {
            System.out.println(ch + " : " + codes.get(ch));
        }

        // Step 5: Encode original message
        StringBuilder encoded = new StringBuilder();

        for (char ch : message.toCharArray()) {
            encoded.append(codes.get(ch));
        }

        System.out.println("\nEncoded Message:");
        System.out.println(encoded);

        // Step 6: Calculate compression statistics
        int originalBits = message.length() * 3;
        int compressedBits = encoded.length();

        double ratio = (double) originalBits /
                       compressedBits;

        double saving = ((double)
            (originalBits - compressedBits) /
            originalBits) * 100;

        System.out.println("\nCompression Results:");
        System.out.println("Original Size   : " +
            originalBits + " bits");
        System.out.println("Compressed Size : " +
            compressedBits + " bits");

        System.out.printf("Compression Ratio: %.2f:1%n",
            ratio);

        System.out.printf("Space Saved      : %.2f%%%n",
            saving);

        sc.close();
    }
}
