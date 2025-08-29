package xyz.yddb.demo;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Tree<E> {
    private Entry<E> root = null;

    private int size = 0;

    public Tree() {

    }

    public int size() {
        return size;
    }


    private void rotateLeft(Entry<E> p) {
        if (p != null) {
            Entry<E> r = p.right;
            p.right = r.left;
            if (r.left != null)
                r.left.parent = p;
            r.parent = p.parent;
            if (p.parent == null)
                root = r;
            else if (p.parent.left == p)
                p.parent.left = r;
            else
                p.parent.right = r;
            r.left = p;
            p.parent = r;
        }
    }

    private void rotateRight(Entry<E> p) {
        if (p != null) {
            Entry<E> l = p.left;
            p.left = l.right;
            if (l.right != null)
                l.right.parent = p;
            l.parent = p.parent;
            if (p.parent == null)
                root = l;
            else if (p.parent.right == p)
                p.parent.right = l;
            else
                p.parent.left = l;
            l.right = p;
            p.parent = l;
        }
    }

    public boolean add(E element) {
        //获取根节点
        Entry<E> t = root;
        //判断根节点是否为空
        if (t == null) {
            // 创建根节点
            root = new Entry<E>(element, null);
            size = 1;
            return true;
        }
        //定义差值
        int cmp;
        //定义父节点
        Entry<E> parent;
        //转换为父接口
        Comparable<? super E> e = (Comparable<? super E>) element;
        //查找可以插入的节点
        do {
            //保存父节点
            parent = t;
            //获取差值
            cmp = e.compareTo(t.element);
            //判断差值
            if (cmp < 0) {
                //获取左节点
                t = t.left;
            } else if (cmp > 0) {
                //获取右节点
                t = t.right;
            } else {
                return false;
            }
        } while (t != null);
        //创建子节点
        Entry<E> child = new Entry(element, parent);
        //判断差值
        if (cmp < 0) {
            //赋值给左节点
            parent.left = child;
        } else {
            //赋值给右节点
            parent.right = child;
        }
        //查找不平衡节点
        while (parent != null) {
            //获取差值
            cmp = e.compareTo(parent.element);
            //判断差值
            if (cmp < 0) {
                //插入节点在父节点的左子树,平衡值++
                parent.balance++;
            } else {
                //插入节点在父节点的左子树,平衡值--
                parent.balance--;
            }
            //判断树是否平衡
            if (parent.balance == 0) {
                break;
            }
            //判断是否最小不平衡子树根节点
            if (Math.abs(parent.balance) == 2) {
                fixAfterInsertion(parent);
                break;
            }
            //向上追溯
            parent = parent.parent;
        }
        //节点数量++
        size++;
        return true;
    }


    private void fixAfterInsertion(Entry<E> p) {
        if (p.balance == 2) {
            leftBalance(p);
        }
        if (p.balance == -2) {
            rightBalance(p);
        }
    }

    private boolean leftBalance(Entry<E> t) {
        boolean heightLower = true;
        Entry<E> l = t.left;
        switch (l.balance) {
            case LH:
                t.balance = l.balance = EH;
                rotateRight(t);
                break;
            case RH:
                Entry<E> rd = l.right;
                switch (rd.balance) {
                    case LH:
                        t.balance = RH;
                        l.balance = EH;
                        break;
                    case EH:
                        t.balance = l.balance = EH;
                        break;
                    case RH:
                        t.balance = EH;
                        l.balance = LH;
                        break;
                }
                rd.balance = EH;
                rotateLeft(t.left);
                rotateRight(t);
                break;
            case EH:
                l.balance = RH;
                t.balance = LH;
                rotateRight(t);
                heightLower = false;
                break;
        }
        return heightLower;
    }


    private boolean rightBalance(Entry<E> t) {
        boolean heightLower = true;
        Entry<E> r = t.right;
        switch (r.balance) {
            case LH:
                Entry<E> ld = r.left;
                switch (ld.balance) {
                    case LH:
                        t.balance = EH;
                        r.balance = RH;
                        break;
                    case EH:
                        t.balance = r.balance = EH;
                        break;
                    case RH:
                        t.balance = LH;
                        r.balance = EH;
                        break;
                }
                ld.balance = EH;
                rotateRight(t.right);
                rotateLeft(t);
                break;
            case RH:
                t.balance = r.balance = EH;
                rotateLeft(t);
                break;
            case EH:
                r.balance = LH;
                t.balance = RH;
                rotateLeft(t);
                heightLower = false;
                break;
        }
        return heightLower;
    }


    private Entry<E> getEntry(Object element) {
        Entry<E> tmp = root;
        Comparable<? super E> e = (Comparable<? super E>) element;
        int c;
        while (tmp != null) {
            c = e.compareTo(tmp.element);
            if (c == 0) {
                return tmp;
            } else if (c < 0) {
                tmp = tmp.left;
            } else {
                tmp = tmp.right;
            }
        }
        return null;
    }


    public boolean remove(Object o) {
        Entry<E> e = getEntry(o);
        if (e != null) {
            deleteEntry(e);
            return true;
        }
        return false;
    }

    private void deleteEntry(Entry<E> p) {
        size--;
        if (p.left != null && p.right != null) {
            Entry<E> s = successor(p);
            p.element = s.element;
            p = s;
        }
        Entry<E> replacement = (p.left != null ? p.left : p.right);

        if (replacement != null) {
            replacement.parent = p.parent;
            if (p.parent == null)
                root = replacement;
            else if (p == p.parent.left)
                p.parent.left = replacement;
            else
                p.parent.right = replacement;

            p.left = p.right = p.parent = null;

            fixAfterDeletion(replacement);

        } else if (p.parent == null) {
            root = null;
        } else {
            fixAfterDeletion(p);
            if (p.parent != null) {
                if (p == p.parent.left)
                    p.parent.left = null;
                else if (p == p.parent.right)
                    p.parent.right = null;
                p.parent = null;
            }
        }
    }

    static <E> Entry<E> successor(Entry<E> t) {
        if (t == null)
            return null;
        else if (t.right != null) {
            Entry<E> p = t.right;
            while (p.left != null)
                p = p.left;
            return p;
        } else {
            Entry<E> p = t.parent;
            Entry<E> ch = t;
            while (p != null && ch == p.right) {
                ch = p;
                p = p.parent;
            }
            return p;
        }
    }


    private void fixAfterDeletion(Entry<E> p) {
        boolean heightLower = true;
        Entry<E> t = p.parent;
        Comparable<? super E> e = (Comparable<? super E>) p.element;
        int cmp;

        while (t != null && heightLower) {
            cmp = e.compareTo(t.element);

            if (cmp >= 0) {
                t.balance++;
            } else {
                t.balance--;
            }
            if (Math.abs(t.balance) == 1) {
                break;
            }
            Entry<E> r = t;

            if (t.balance == 2) {
                heightLower = leftBalance(r);
            } else if (t.balance == -2) {
                heightLower = rightBalance(r);
            }
            t = t.parent;
        }
    }


    private static final int LH = 1;
    private static final int EH = 0;
    private static final int RH = -1;


    static class Entry<E> {
        E element;
        Entry<E> parent;
        Entry<E> left;
        Entry<E> right;
        int balance = EH;

        public Entry(E element, Entry<E> parent) {
            this.element = element;
            this.parent = parent;
        }

        public Entry() {
        }

        @Override
        public String toString() {
            return element + " BF=" + balance;
        }

    }


    private class BinarySortIterator implements Iterator<E> {
        Entry<E> next;
        Entry<E> lastReturned;

        public BinarySortIterator() {
            Entry<E> s = root;
            if (s != null) {
                while (s.left != null) {
                    s = s.left;
                }
            }
            next = s;
        }

        @Override
        public boolean hasNext() {
            return next != null;
        }

        @Override
        public E next() {
            Entry<E> e = next;
            if (e == null)
                throw new NoSuchElementException();
            next = successor(e);
            lastReturned = e;
            return e.element;
        }

        @Override
        public void remove() {
            if (lastReturned == null)
                throw new IllegalStateException();
            if (lastReturned.left != null && lastReturned.right != null)
                next = lastReturned;
            deleteEntry(lastReturned);
            lastReturned = null;
        }
    }

    public Iterator<E> itrator() {
        return new BinarySortIterator();
    }


    private int treeHeight(Entry<E> p) {
        if (p == null) {
            return -1;
        }
        return 1 + Math.max(treeHeight(p.left), treeHeight(p.right));
    }
    /**
     * 前序遍历
     */
    public void preOrder(Entry<E> entry) {
        if (entry != null) {
            System.out.print(entry.element + " ");
            preOrder(entry.left);
            preOrder(entry.right);
        }
    }

    /**
     * 中序遍历
     */
    public void midOrder(Entry<E> entry) {
        if (entry != null) {
            midOrder(entry.left);
            System.out.print(entry.element + " ");
            midOrder(entry.right);
        }
    }

    /**
     * 后序遍历
     */
    public void posOrder(Entry<E> entry) {
        if (entry != null) {
            posOrder(entry.left);
            posOrder(entry.right);
            System.out.print(entry.element + " ");
        }
    }

    public Entry<E> getRoot() {
        return root;
    }

    public void setRoot(Entry<E> root) {
        this.root = root;
    }
}