import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/place.dart';

class PlaceApiService {
  static const String baseUrl = 'http://localhost:8080';

  Future<List<Place>> getAllPlace() async {
    final url = Uri.parse('$baseUrl/api/places');

    final response = await http.get(url);

    if (response.statusCode == 200) {
      final List<dynamic> data = jsonDecode(response.body);
      return data.map((json) => Place.fromJson(json)).toList();
    } else {
      throw Exception(
          'Failed to load places. Status code: ${response.statusCode}');
    }
  }
}
