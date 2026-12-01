#ifndef SOL_WEATHER_CONTAINER_H
#define SOL_WEATHER_CONTAINER_H

#include <array>
#include <cstdint>
#include <string>

#define FORECAST_LENGTH 12

using std::array;
using std::string;

struct Location{
	float latitude = 0;
	float longitude = 0;
	string name = {};
};

struct Temperature{
	array<int16_t, FORECAST_LENGTH> forecast = {}; //all entries are initialized to 0
	int16_t currentTemp = 0;
	int8_t high = -1; //idx of high temp
	int8_t low = -1;  //idx of low temp

	Temperature();
};

struct Precipitation{
	uint8_t currentChance = 0;
	array<uint8_t, FORECAST_LENGTH> forecast = {}; //all entries are initialized to 0

	Precipitation();
};

struct UvIndex{
	int8_t value = 0;
};

struct MoonPhase{
	int8_t currentPhase = 0;
};

/**
  * Contains all relevant information for 12 hour weather forecast
  *
  * TODO include initial function for loading data from api
  */
class Weather{
	public:
		Weather();
	private:
		Location loc;
		Temperature temp;
		Precipitation rain;
		UvIndex uv;
		MoonPhase moon;
};

#endif //SOL_WEATHER_CONTAINER_H
