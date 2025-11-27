class Place {
  final int id;
  final String name;
  final String country;
  final String imageUrl;
  final String description;

  Place({
    required this.id,
    required this.name,
    required this.country,
    required this.imageUrl,
    required this.description,
  });

  factory Place.fromJson(Map<String, dynamic> json) {
    return Place(
      id: (json['id'] ?? 0) as int,
      name: json['name'] ?? '',
      country: json['country'] ?? '',
      imageUrl: json['imageUrl'] ?? '',
      description: json['description'] ?? '',
    );
  }
}
