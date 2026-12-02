package com.example.lab1_thing.util

import com.example.lab1_thing.entity.ArtistEntity
import com.example.lab1_thing.entity.TrackEntity
import com.example.lab1_thing.entity.TrackWithArtist
import com.example.lab1_thing.model.Artist
import com.example.lab1_thing.model.Track
import com.example.lab1_thing.dto.UserDto
import com.example.lab1_thing.dto.PostDto

// domain → entity
fun Artist.toEntity() = ArtistEntity(
    name = this.name,
    country = this.country,
    id = this.id
)

fun Track.toEntity() = TrackEntity(
    title = this.title,
    durationSec = this.durationSec,
    artistId = this.artist?.id,
    id = this.id
)

// entity → domain
fun ArtistEntity.toDomain() = Artist(
    name = this.name,
    country = this.country,
    id = this.id
)

fun TrackWithArtist.toDomain() = Track(
    title = this.trackEntity.title,
    durationSec = this.trackEntity.durationSec,
    artist = this.artistEntity?.toDomain(),
    id = this.trackEntity.id
)
// ── DTO → Domain ──
fun UserDto.toDomain() = Artist(
    name = this.name,
    country = this.address.city,
    id = 0   // id згенерує БД при вставці
)

fun PostDto.toDomain(artist: Artist?) = Track(
    title = this.title,
    durationSec = this.body.length,   // умовна тривалість = довжина тексту
    artist = artist,
    id = 0
)