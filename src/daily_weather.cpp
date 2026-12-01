#include <iostream>
#include <string>

using namespace std;

//TODO change cloud cover from oktas to % DONE
//TODO add windspeed
//TODO add Humidty
//TODO add UV index

//Cloud Cover function, take in cloud cover as a value from 0 to 100 and adds the appropriate description to the weather string.
//Descriptions of cloud covertaken from: https://www.eoas.ubc.ca/courses/atsc113/flying/met_concepts/01-met_concepts/01c-cloud_coverage/index.html
void Skies(float cloud_cover, string& weather){
    if (cloud_cover == 0 && cloud_cover < 10) {
        weather += "Clear Skies";
}

    else if (cloud_cover >= 10 &&  cloud_cover < 25){
        weather += "A few Clouds";
}

    else if (cloud_cover >= 25 &&  cloud_cover < 50){
        weather += "Scattered Clouds";
}

    else if (cloud_cover >= 50 && cloud_cover < 87.5){
        weather += "Broken Clouds";
}

    else if (cloud_cover >= 87.5){
        weather += "Overcast Skies";
}
    else {
        std::cerr << "Invalid cloud_cover value\n";
    }

}

//temperature function, take temp as an int and adds appropriate description to the weather string
void Tempature(float temp, string& weather){

    if (temp < 0){
        weather += "Freezing";
    }

    else if (temp >= 0 && temp < 40){
        weather += "Cold";
    }

    else if (temp >= 40 && temp < 50){
        weather += "Cool";
    }

    else if (temp >= 50 && temp < 60){
        weather += "Mild";
    }

    else if (temp >= 60 && temp < 70){
        weather += "Warm";
    }

    else if (temp >= 70 && temp < 90){
        weather += "Hot";
    }

    else if (temp >= 100){
        weather += "Very Hot";
    }

    else {
        std::cerr << "Invalid Temperature Value";
        return;
    }

}

//Rain function, takes precipitation as a float (metric is mm/hour) and adds appropriate description to the weather string
//descriptions taken from https://rainsimulator.com/guides/intensity-categories/
void Rain(float precipitation, string& weather){


    if (precipitation > 0 && precipitation < 1){
        weather += "Intermittent Drizzle";
    }

    else if (precipitation >= 1 && precipitation < 2.5){
        weather += "Light Rain";
    }

    else if (precipitation >= 2.5 && precipitation < 10){
        weather += "Moderate Rain";
    }

    else if (precipitation >= 10 && precipitation < 50){
        weather += "Heavy Rain";
    }

    else if (precipitation >= 50){
        weather += "Violent Rain";
    }

    else {
        std::cerr << "Invalid Precipitation Value";
        return;
    }
}

//Converts temp from F to C
void convert_temp(float& temp){
    float ftemp = temp;
    temp = (ftemp - 32) * (5/9);
    return;

}



int main()
{

float temp = 75;
float cloud_cover = 3;
float precipitation = 10;
float UV;
char loop; //remove for full implimentation

//algorythm is in a do while loop for easy testing, not needed for full implimentation
do {

string weather = "";

//used for testing
cout << "Enter Cloud Cover: ";
cin >> cloud_cover;

cout << "Enter Temp: ";
cin >> temp;

cout << "Enter Precipitation (mm/h): ";
cin >> precipitation;

Tempature(temp, weather);

weather += ", with ";


Skies(cloud_cover, weather);

//only run the rain function if precipitation is above 0
if (precipitation != 0) {
    weather += " and ";
    Rain(precipitation, weather);
}




cout << "Your day will be: " << weather;

cout << "\nContinue? (y/n)";
cin >> loop;


}while (loop == 'y');

    return 0;
}
