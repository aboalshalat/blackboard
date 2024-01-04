#include <stdio.h>
#include "stdlib.h"
#include<string.h>
#include <math.h>
#include "analysis.h"

typedef double (*function)(double x);
double h = 0.001;

double absolut(double value){
    if(value<0){
        return (-1)* value;
    }
    return value;
}

double differentiate(function f , double x, double accuracy){
    double before = 0, after = 1;
    for (int i = 0; (absolut(after-before) > accuracy); ++i) {
        if(i > 100){
            errors();
            return -1;
        }
        before = after;
        after = (f(x+h)-f(x-h))/(2*h);
    }
    return after;
}

double integrate(function f, double a, double b, double accuracy){
    double hn, before = 0, after = 1, sum, eps = 1;
    after = 0.5 * (f(a) + f(b));

    for (int n = 1; absolut(after-before) > accuracy; ++n) {
        if(n > 10000){
            errors();
            return -1;
        }
        before = after;
        sum = 0;
        hn = (b-a) / n;
        for (int j = 0; j < n; ++j) {
            sum += f(a+hn/2+j*hn);
        }
        after = 0.5 * (before + hn*sum);
        eps = (4*after - before)/3;
    }
    return after;
}
char* errors(){
    //char* error = calloc(50,sizeof (char));
    char* error;
    if (error == NULL){
        exit(-1);
    }
    sprintf(error,"Error: %s","not terminating");
    return error;
}

double func(double x){
    return (4)* pow(x,3);
}


