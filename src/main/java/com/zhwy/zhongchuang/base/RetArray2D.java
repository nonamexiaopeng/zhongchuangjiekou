package com.zhwy.zhongchuang.base;

import java.io.Serializable;
import java.util.ArrayList;

public class RetArray2D implements Serializable {
    private static final long serialVersionUID = 232379938691720790L;

    /** 返回检索结果 */
    private ArrayList<String[]> datas = new ArrayList<String[]>();
    /** 请求信息 */
    private RequestInfo requestInfo = null;
    /** 检索要素名称 */
    String[] elementNames = null;
    /** 行个数 */
    private int row = 0;
    /** 列个数 */
    private int col = 0;

    public RetArray2D() {
    }

    public ArrayList<String[]> getDatas() {
        return datas;
    }

    public void setDatas(ArrayList<String[]> datas) {
        this.datas = datas;
        if ((datas == null) || (datas.isEmpty())) {
            return;
        }
        row = datas.size();
        col = datas.get(0).length;
    }

    public RequestInfo getRequestInfo() {
        return requestInfo;
    }

    public void setRequestInfo(RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    /**
     * 合并二维数据
     * @param retArray2D 待合并的二维数据
     */
    public void merge(RetArray2D retArray2D) {
        if (retArray2D != null) {
            for (int i = 0; i < retArray2D.getDatas().size(); i++) {
                addData(retArray2D.getDatas().get(i));
            }
        }
        if ((datas == null) || (datas.isEmpty())) {
            return;
        }
        row = datas.size();
        col = datas.get(0).length;
        requestInfo.setRowCount(row);
    }

    /**
     * 添加一行数据
     * @param row 一行数据
     */
    public void addData(String[] row) {
        if ((row != null) && (row.length > 0)) {
            datas.add(row);
        }
        col = row.length;
    }

    /**
     * 输出数据
     */
    public void printData() {
        if ((datas != null) && (datas.size() > 0)) {
            for (int i = 0; i < datas.size(); i++) {
                for (int j = 0; j < datas.get(i).length; j++) {
                    System.out.print(datas.get(i)[j] + "--");
                }
                System.out.println();
            }
        }
    }

    public String[] getElementNames() {
        return elementNames;
    }

    public void setElementNames(String[] elementNames) {
        this.elementNames = elementNames;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }
}
