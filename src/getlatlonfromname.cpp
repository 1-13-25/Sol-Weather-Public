
#include <iostream>
#include <cstdlib>

using namespace std;

int main()
{
    string location;

    cout << "Enter location: ";
    getline(cin, location);

    string command =
        "powershell -Command \""
        "$r=Invoke-RestMethod 'https://geocoding-api.open-meteo.com/v1/search?name="
        + location +
        "&count=1'; "
        "Write-Host ('Latitude: ' + $r.results[0].latitude); "
        "Write-Host ('Longitude: ' + $r.results[0].longitude)\"";

    system(command.c_str());

    return 0;
}


// START
// ask user to enter a location
// read the location
// send the location to Open-Meteo API
// Get the API response
// print the latitude
// Print the longitude
// END
