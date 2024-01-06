extern "C" {
#include "analysis.h"

char errorMessage[50];
int calls;
double error;
double h = 0.001;

double absolut(double value){
    if(value<0){
        return (-1)* value;
    }
    return value;
}

double differentiate(function f , double x, double accuracy){
    sprintf(errorMessage,"");
    double before = 0, after = 1;
    double h = 0.001;
    calls = 0;
    int i;
    error = 1;
    for (i = 0; (absolut(error) > accuracy); ++i) {
        if(i > 14){
            sprintf(errorMessage,"f'(%f) is not divergent\n",x);
            printf("%s",errorMessage);
            return -1;
        }
        h/=2;
        before = after;
        calls+=2;
        after = (f(x+h)-f(x-h))/(2*h);
        error = after-before;
    }
    return after;
}

double integrate(function f, double a, double b, double accuracy){
    sprintf(errorMessage,"");
    accuracy*=0.001;
    double hn, before = 0, after = 1, sum, eps = 1;
    after = 0.5 * (f(a) + f(b));
    double h = 0.0001;
    calls = 0;
    error = 1;
    for (int n = 1; absolut(error) > accuracy; ++n) {
        ++calls;
        if(n > 1000){
            sprintf(errorMessage,"F(%f)-F(%f) is not divergent\n",a,b);
            printf("%s",errorMessage);
            return -1;
        }
        h/=2;
        before = after;
        sum = 0;
        hn = (b-a) / n;
        for (int j = 0; j < n; ++j) {
            sum += f(a+hn/2+j*hn);
        }
        after = 0.5 * (before + hn*sum);
        error = after-before;
        eps = (4*after - before)/3;
    }
    return after;
}
char* errors(){
    //sprintf(errorMessage,"not divergent\n");
    return errorMessage;
}

double func(double x){
    return (4)* pow(x,3);
}
}


