package stock;

import model.Stock;

public class StockRegistry {

    private StockRegistryNode root;

    private int height(StockRegistryNode node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(StockRegistryNode node) {
        return node == null ? 0 :
                height(node.left) - height(node.right);
    }

    private StockRegistryNode balanceRegistryRight(StockRegistryNode y) {

        StockRegistryNode x = y.left;
        StockRegistryNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    private StockRegistryNode balanceRegistryLeft(StockRegistryNode x) {

        StockRegistryNode y = x.right;
        StockRegistryNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    public void registerStock(Stock stock) {
        root = registerStock(root, stock);
    }

    private StockRegistryNode registerStock(StockRegistryNode node, Stock stock) {

        if (node == null)
            return new StockRegistryNode(stock);

        if (stock.getStockId() < node.stock.getStockId())
            node.left = registerStock(node.left, stock);

        else if (stock.getStockId() > node.stock.getStockId())
            node.right = registerStock(node.right, stock);

        else
            return node;

        node.height =
                1 + Math.max(height(node.left),
                        height(node.right));

        int balance = getBalance(node);

        if (balance > 1 &&
                stock.getStockId() < node.left.stock.getStockId())
            return balanceRegistryRight(node);

        if (balance < -1 &&
                stock.getStockId() > node.right.stock.getStockId())
            return balanceRegistryLeft(node);

        if (balance > 1 &&
                stock.getStockId() > node.left.stock.getStockId()) {

            node.left = balanceRegistryLeft(node.left);
            return balanceRegistryRight(node);
        }

        if (balance < -1 &&
                stock.getStockId() < node.right.stock.getStockId()) {

            node.right = balanceRegistryRight(node.right);
            return balanceRegistryLeft(node);
        }

        return node;
    }

    public Stock findStock(int id) {

        StockRegistryNode current = root;

        while (current != null) {

            if (id == current.stock.getStockId())
                return current.stock;

            if (id < current.stock.getStockId())
                current = current.left;
            else
                current = current.right;
        }

        return null;
    }

    public void displayStocks() {
        listRegisteredStocksSequentially(root);
    }

    public void unregisterStock(int id) {

        root = unregisterStock(root, id);
    }

    private StockRegistryNode unregisterStock(
            StockRegistryNode node,
            int id) {

        if(node == null)
            return node;

        if(id < node.stock.getStockId()) {

            node.left =
                    unregisterStock(node.left, id);
        }

        else if(id > node.stock.getStockId()) {

            node.right =
                    unregisterStock(node.right, id);
        }

        else {

            if(node.left == null
                    || node.right == null) {

                StockRegistryNode temp;

                if(node.left != null)
                    temp = node.left;
                else
                    temp = node.right;

                if(temp == null) {

                    node = null;
                }
                else {

                    node = temp;
                }
            }

            else {

                StockRegistryNode temp =
                        findLowestIdNode(
                                node.right);

                node.stock =
                        temp.stock;

                node.right =
                        unregisterStock(
                                node.right,
                                temp.stock
                                    .getStockId());
            }
        }

        if(node == null)
            return node;

        node.height =
                Math.max(
                        height(node.left),
                        height(node.right))
                        + 1;

        int balance =
                getBalance(node);

        if(balance > 1
                &&
                getBalance(node.left) >= 0)

            return balanceRegistryRight(node);

        if(balance > 1
                &&
                getBalance(node.left) < 0) {

            node.left =
                    balanceRegistryLeft(node.left);

            return balanceRegistryRight(node);
        }

        if(balance < -1
                &&
                getBalance(node.right) <= 0)

            return balanceRegistryLeft(node);

        if(balance < -1
                &&
                getBalance(node.right) > 0) {

            node.right =
                    balanceRegistryRight(node.right);

            return balanceRegistryLeft(node);
        }

        return node;
    }

    private StockRegistryNode findLowestIdNode(
            StockRegistryNode node) {

        StockRegistryNode current = node;

        while(current.left != null) {

            current = current.left;
        }

        return current;
    }

    private void listRegisteredStocksSequentially(StockRegistryNode node) {

        if (node != null) {

            listRegisteredStocksSequentially(node.left);

            System.out.println(node.stock);

            listRegisteredStocksSequentially(node.right);
        }
    }
}
