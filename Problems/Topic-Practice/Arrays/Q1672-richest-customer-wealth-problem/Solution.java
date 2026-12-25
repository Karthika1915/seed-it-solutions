/**
 * Problem: Q1672 - Richest Customer Wealth Problem
 * Category: Arrays
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: LCD
 * Tags: array, matrix
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-25
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.io.*;
import java.util.*;
import java.util.regex.*;

// ---------------------------------------------------------------------
// YOUR SOLUTION  <- Write your code inside the function below
// ---------------------------------------------------------------------
class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        for(int i=0;i<accounts.length;i++){
            int sum=0;
            for(int j=0;j<accounts[i].length;j++){
                sum+=accounts[i][j];
            }
            if(sum>max){
                max=sum;
            }
        }
        return max;
    }
}

// ---------------------------------------------------------------------
// DRIVER  (do not modify)
// ---------------------------------------------------------------------
public class Main {
    static String _s;
    static int _p;
    static void skipWS() {
        while (_p < _s.length() && (_s.charAt(_p)==' ' || _s.charAt(_p)==',' || _s.charAt(_p)=='\t' || _s.charAt(_p)=='\n' || _s.charAt(_p)=='\r')) _p++;
    }
    static String nextTok() {
        skipWS();
        if (_p >= _s.length()) return "";
        char c = _s.charAt(_p);
        if (c == '[') {
            int d = 0, st = _p; boolean inQ = false, esc = false;
            while (_p < _s.length()) {
                char x = _s.charAt(_p++);
                if (inQ) {
                    if (esc) esc = false;
                    else if (x == '\\') esc = true;
                    else if (x == '"') inQ = false;
                } else {
                    if (x == '"') { inQ = true; esc = false; }
                    else if (x == '[') d++;
                    else if (x == ']') { d--; if (d == 0) break; }
                }
            }
            return _s.substring(st, _p);
        } else if (c == '"') {
            int st = _p++; boolean esc = false;
            while (_p < _s.length()) {
                char x = _s.charAt(_p++);
                if (esc) esc = false;
                else if (x == '\\') esc = true;
                else if (x == '"') break;
            }
            return _s.substring(st, _p);
        } else {
            int st = _p;
            while (_p < _s.length() && _s.charAt(_p)!=',' && _s.charAt(_p)!=']' && _s.charAt(_p)!=' ' && _s.charAt(_p)!='\n' && _s.charAt(_p)!='\r') _p++;
            return _s.substring(st, _p);
        }
    }
    static String unq(String t) {
        t = t.trim();
        if (t.length() >= 2 && t.charAt(0) == '"' && t.charAt(t.length()-1) == '"') t = t.substring(1, t.length()-1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c == '\\' && i + 1 < t.length()) {
                char n = t.charAt(++i);
                if (n == 'n') sb.append('\n'); else if (n == 't') sb.append('\t');
                else if (n == 'r') sb.append('\r'); else sb.append(n);
            } else sb.append(c);
        }
        return sb.toString();
    }
    static List<String> splitArr(String a) {
        List<String> out = new ArrayList<>();
        a = a.trim();
        if (a.length() < 2 || a.equals("[]")) return out;
        String inn = a.substring(1, a.length()-1).trim();
        if (inn.isEmpty()) return out;
        int d = 0, st = 0; boolean inQ = false, esc = false;
        for (int i = 0; i < inn.length(); i++) {
            char c = inn.charAt(i);
            if (inQ) {
                if (esc) esc = false;
                else if (c == '\\') esc = true;
                else if (c == '"') inQ = false;
            } else {
                if (c == '"') { inQ = true; esc = false; }
                else if (c == '[' || c == '{') d++;
                else if (c == ']' || c == '}') d--;
                else if (c == ',' && d == 0) { out.add(inn.substring(st, i).trim()); st = i + 1; }
            }
        }
        out.add(inn.substring(st).trim());
        return out;
    }
    static int pInt(String t) { t = t.trim(); return (t.isEmpty() || t.equals("null")) ? 0 : Integer.parseInt(t); }
    static long pLong(String t) { t = t.trim(); return (t.isEmpty() || t.equals("null")) ? 0L : Long.parseLong(t); }
    static double pDbl(String t) { t = t.trim(); return (t.isEmpty() || t.equals("null")) ? 0.0 : Double.parseDouble(t); }
    static boolean pBool(String t) { return t.trim().equals("true"); }
    static char pChar(String t) { String s = unq(t); return s.isEmpty() ? '\0' : s.charAt(0); }
    static int[] pIntArr(String t) { List<String> ps = splitArr(t); int[] r = new int[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=pInt(ps.get(i)); return r; }
    static long[] pLongArr(String t) { List<String> ps = splitArr(t); long[] r = new long[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=pLong(ps.get(i)); return r; }
    static double[] pDblArr(String t) { List<String> ps = splitArr(t); double[] r = new double[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=pDbl(ps.get(i)); return r; }
    static boolean[] pBoolArr(String t) { List<String> ps = splitArr(t); boolean[] r = new boolean[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=pBool(ps.get(i)); return r; }
    static char[] pCharArr(String t) { List<String> ps = splitArr(t); char[] r = new char[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=pChar(ps.get(i)); return r; }
    static String[] pStrArr(String t) { List<String> ps = splitArr(t); String[] r = new String[ps.size()]; for(int i=0;i<ps.size();i++) r[i]=unq(ps.get(i)); return r; }
    static int[][] pInt2D(String t) { List<String> ps = splitArr(t); int[][] r = new int[ps.size()][]; for(int i=0;i<ps.size();i++) r[i]=pIntArr(ps.get(i)); return r; }
    static long[][] pLong2D(String t) { List<String> ps = splitArr(t); long[][] r = new long[ps.size()][]; for(int i=0;i<ps.size();i++) r[i]=pLongArr(ps.get(i)); return r; }
    static double[][] pDbl2D(String t) { List<String> ps = splitArr(t); double[][] r = new double[ps.size()][]; for(int i=0;i<ps.size();i++) r[i]=pDblArr(ps.get(i)); return r; }
    static char[][] pChar2D(String t) { List<String> ps = splitArr(t); char[][] r = new char[ps.size()][]; for(int i=0;i<ps.size();i++) r[i]=pCharArr(ps.get(i)); return r; }
    static String[][] pStr2D(String t) { List<String> ps = splitArr(t); String[][] r = new String[ps.size()][]; for(int i=0;i<ps.size();i++) r[i]=pStrArr(ps.get(i)); return r; }
    static List<Integer> toIntList(int[] a) { List<Integer> r=new ArrayList<>(); for(int x:a) r.add(x); return r; }
    static List<Long> toLongList(long[] a) { List<Long> r=new ArrayList<>(); for(long x:a) r.add(x); return r; }
    static List<Double> toDblList(double[] a) { List<Double> r=new ArrayList<>(); for(double x:a) r.add(x); return r; }
    static List<Boolean> toBoolList(boolean[] a) { List<Boolean> r=new ArrayList<>(); for(boolean x:a) r.add(x); return r; }
    static List<String> toStrList(String[] a) { return new ArrayList<>(Arrays.asList(a)); }
    static List<List<Integer>> toInt2DList(int[][] a) { List<List<Integer>> r=new ArrayList<>(); for(int[] x:a) r.add(toIntList(x)); return r; }
    static List<List<Long>> toLong2DList(long[][] a) { List<List<Long>> r=new ArrayList<>(); for(long[] x:a) r.add(toLongList(x)); return r; }
    static List<List<String>> toStr2DList(String[][] a) { List<List<String>> r=new ArrayList<>(); for(String[] x:a) r.add(toStrList(x)); return r; }
    static String escJson(String s) {
        if (s == null) return "null";
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"') sb.append("\\\"");
            else if (c == '\\') sb.append("\\\\");
            else if (c == '\n') sb.append("\\n");
            else if (c == '\r') sb.append("\\r");
            else if (c == '\t') sb.append("\\t");
            else sb.append(c);
        }
        sb.append('"');
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder(); String line;
        while ((line = br.readLine()) != null) { if (sb.length() > 0) sb.append('\n'); sb.append(line); }
        String raw = sb.toString().trim(); if (raw.isEmpty()) return;
        if (raw.startsWith("[") && raw.endsWith("]")) { List<String> top = splitArr(raw); if (top.size() == 1 && (top.get(0).startsWith("[") || top.get(0).equals("null"))) _s = top.get(0); else _s = raw; } else _s = raw;
        _p = 0;
        int[][] a0 = pInt2D(nextTok());
        int res = new Solution().maximumWealth(a0);
        System.out.println(res);
    }
}
