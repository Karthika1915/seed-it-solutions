/**
 * Problem: Q3099 - Harshad Number Problem
 * Category: Math
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: LCD
 * Tags: math
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-24
 * Language: c
 * Test Cases: 30 / 30 Passed (100%)
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include <ctype.h>
#include <limits.h>
#include <math.h>

// ---------------------------------------------------------------------
// YOUR SOLUTION  <- Write your code inside the function below
// ---------------------------------------------------------------------
int sumOfTheDigitsOfHarshadNumber(int x) {
    int temp=x;
    int sum=0;
    while(temp>0){
        int rem=temp%10;
        sum+=rem;
        temp/=10;
    }
    if(x%sum==0){
        return sum;
    }else{
        return -1;
    }
}

// ---------------------------------------------------------------------
// DRIVER  (do not modify)
// ---------------------------------------------------------------------
typedef struct { const char* s; int pos; int len; } _CTok;
static void _c_skip(_CTok* t) { while (t->pos < t->len && (t->s[t->pos]==' '||t->s[t->pos]==','||t->s[t->pos]=='\t'||t->s[t->pos]=='\n'||t->s[t->pos]=='\r')) t->pos++; }
static char* _c_next(_CTok* t) {
    _c_skip(t);
    if (t->pos >= t->len) return NULL;
    int st = t->pos;
    if (t->s[t->pos] == '[') {
        int d = 0; bool inQ = false, esc = false;
        while (t->pos < t->len) {
            char c = t->s[t->pos++];
            if (inQ) {
                if (esc) esc = false;
                else if (c == '\\') esc = true;
                else if (c == '"') inQ = false;
            } else {
                if (c == '"') { inQ = true; esc = false; }
                else if (c == '[') d++;
                else if (c == ']') { d--; if (d == 0) break; }
            }
        }
    } else if (t->s[t->pos] == '"') {
        t->pos++; bool esc = false;
        while (t->pos < t->len) {
            char c = t->s[t->pos++];
            if (esc) esc = false;
            else if (c == '\\') esc = true;
            else if (c == '"') break;
        }
    } else {
        while (t->pos < t->len && t->s[t->pos]!=',' && t->s[t->pos]!=']' && t->s[t->pos]!=' ' && t->s[t->pos]!='\n' && t->s[t->pos]!='\r') t->pos++;
    }
    int n = t->pos - st; char* r = (char*)malloc(n + 1); memcpy(r, t->s + st, n); r[n] = '\0'; return r;
}
static char* _c_unq(const char* t) {
    if (!t) { char* e = (char*)malloc(1); e[0]='\0'; return e; }
    int len = (int)strlen(t), st = 0, en = len;
    while (st < en && isspace((unsigned char)t[st])) st++;
    while (en > st && isspace((unsigned char)t[en-1])) en--;
    if (en - st >= 2 && t[st] == '"' && t[en-1] == '"') { st++; en--; }
    char* r = (char*)malloc(en - st + 1); int j = 0;
    for (int i = st; i < en; i++) {
        if (t[i] == '\\' && i + 1 < en) {
            char nx = t[++i];
            if (nx == 'n') r[j++] = '\n'; else if (nx == 't') r[j++] = '\t';
            else if (nx == 'r') r[j++] = '\r'; else r[j++] = nx;
        } else r[j++] = t[i];
    }
    r[j] = '\0'; return r;
}
static char** _c_splitArr(const char* a, int* outN) {
    *outN = 0; if (!a) return NULL;
    int len = (int)strlen(a), st = 0, en = len;
    while (st < en && isspace((unsigned char)a[st])) st++;
    while (en > st && isspace((unsigned char)a[en-1])) en--;
    if (en - st < 2 || a[st] != '[') return NULL;
    st++; en--;
    while (st < en && isspace((unsigned char)a[st])) st++;
    if (st >= en) return NULL;
    int cap = 16, n = 0; char** out = (char**)malloc(cap * sizeof(char*));
    int d = 0, cur = st; bool inQ = false, esc = false;
    for (int i = st; i < en; i++) {
        char c = a[i];
        if (inQ) {
            if (esc) esc = false;
            else if (c == '\\') esc = true;
            else if (c == '"') inQ = false;
        } else {
            if (c == '"') { inQ = true; esc = false; }
            else if (c == '[' || c == '{') d++;
            else if (c == ']' || c == '}') d--;
            else if (c == ',' && d == 0) {
                int l = i - cur; char* item = (char*)malloc(l + 1); memcpy(item, a + cur, l); item[l] = '\0';
                if (n == cap) { cap *= 2; out = (char**)realloc(out, cap * sizeof(char*)); }
                out[n++] = item; cur = i + 1;
            }
        }
    }
    int l = en - cur; char* item = (char*)malloc(l + 1); memcpy(item, a + cur, l); item[l] = '\0';
    if (n == cap) { cap *= 2; out = (char**)realloc(out, cap * sizeof(char*)); }
    out[n++] = item; *outN = n; return out;
}
static int _c_pInt(const char* t) { return (!t || strstr(t,"null")) ? 0 : (int)strtol(t, NULL, 10); }
static long long _c_pLong(const char* t) { return (!t || strstr(t,"null")) ? 0LL : strtoll(t, NULL, 10); }
static double _c_pDbl(const char* t) { return (!t || strstr(t,"null")) ? 0.0 : strtod(t, NULL); }
static bool _c_pBool(const char* t) { return t && strstr(t, "true") != NULL; }
static char _c_pChar(const char* t) { char* u = _c_unq(t); char c = u[0]; free(u); return c; }
static int* _c_pIntArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); int* r = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pInt(ps[i]); return r; }
static long long* _c_pLongArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); long long* r = (*sz > 0) ? (long long*)malloc(*sz * sizeof(long long)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pLong(ps[i]); return r; }
static double* _c_pDblArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); double* r = (*sz > 0) ? (double*)malloc(*sz * sizeof(double)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pDbl(ps[i]); return r; }
static bool* _c_pBoolArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); bool* r = (*sz > 0) ? (bool*)malloc(*sz * sizeof(bool)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pBool(ps[i]); return r; }
static char* _c_pCharArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); char* r = (*sz > 0) ? (char*)malloc(*sz * sizeof(char)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pChar(ps[i]); return r; }
static char** _c_pStrArr(const char* t, int* sz) { char** ps = _c_splitArr(t, sz); char** r = (*sz > 0) ? (char**)malloc(*sz * sizeof(char*)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_unq(ps[i]); return r; }
static int** _c_pInt2D(const char* t, int* sz, int** csz) { char** ps = _c_splitArr(t, sz); int** r = (*sz > 0) ? (int**)malloc(*sz * sizeof(int*)) : NULL; *csz = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pIntArr(ps[i], &(*csz)[i]); return r; }
static long long** _c_pLong2D(const char* t, int* sz, int** csz) { char** ps = _c_splitArr(t, sz); long long** r = (*sz > 0) ? (long long**)malloc(*sz * sizeof(long long*)) : NULL; *csz = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pLongArr(ps[i], &(*csz)[i]); return r; }
static double** _c_pDbl2D(const char* t, int* sz, int** csz) { char** ps = _c_splitArr(t, sz); double** r = (*sz > 0) ? (double**)malloc(*sz * sizeof(double*)) : NULL; *csz = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pDblArr(ps[i], &(*csz)[i]); return r; }
static char** _c_pChar2D(const char* t, int* sz, int** csz) { char** ps = _c_splitArr(t, sz); char** r = (*sz > 0) ? (char**)malloc(*sz * sizeof(char*)) : NULL; *csz = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pCharArr(ps[i], &(*csz)[i]); return r; }
static char*** _c_pStr2D(const char* t, int* sz, int** csz) { char** ps = _c_splitArr(t, sz); char*** r = (*sz > 0) ? (char***)malloc(*sz * sizeof(char**)) : NULL; *csz = (*sz > 0) ? (int*)malloc(*sz * sizeof(int)) : NULL; for (int i=0;i<*sz;i++) r[i] = _c_pStrArr(ps[i], &(*csz)[i]); return r; }
static void _c_printStr(const char* s) {
    if (!s) { printf("\"\""); return; }
    putchar('"');
    for (; *s; s++) {
        if (*s == '"') printf("\\\"");
        else if (*s == '\\') printf("\\\\");
        else if (*s == '\n') printf("\\n");
        else if (*s == '\r') printf("\\r");
        else if (*s == '\t') printf("\\t");
        else putchar(*s);
    }
    putchar('"');
}

int main(void) {
    size_t cap = 65536, len = 0; char* raw = (char*)malloc(cap); int ch;
    while ((ch = getchar()) != EOF) { if (len + 2 >= cap) { cap *= 2; raw = (char*)realloc(raw, cap); } raw[len++] = (char)ch; }
    raw[len] = '\0';
    while (len > 0 && isspace((unsigned char)raw[len-1])) raw[--len] = '\0';
    char* src = raw; while (*src && isspace((unsigned char)*src)) src++;
    if (!*src) return 0;
    int sl = (int)strlen(src); if (sl>=2 && src[0]=='[' && src[sl-1]==']'){src[sl-1]='\0'; src++;}
    _CTok tok = {src, 0, (int)strlen(src)};
    int a0 = _c_pInt(_c_next(&tok));
    int res = sumOfTheDigitsOfHarshadNumber(a0);
    printf("%d\n", res);
    return 0;
}
